package by.gp_solution.gp_solution_test_task.service;

import by.gp_solution.gp_solution_test_task.dto.HotelCreateDto;
import by.gp_solution.gp_solution_test_task.dto.HotelDto;
import by.gp_solution.gp_solution_test_task.dto.HotelShortDto;
import by.gp_solution.gp_solution_test_task.entity.Hotel;
import by.gp_solution.gp_solution_test_task.mapper.HotelMapper;
import by.gp_solution.gp_solution_test_task.repository.HotelRepository;
import by.gp_solution.gp_solution_test_task.specification.HotelSpecs;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public List<HotelShortDto> searchHotels(String name, String brand, String city, String country, List<String> amenities) {
        Specification<Hotel> spec = HotelSpecs.withFilters(name, brand, city, country, amenities);

        return hotelRepository.findAll(spec).stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    public List<HotelShortDto> getAllHotelsShortInfo() {
        return this.hotelRepository.findAll().stream().map(hotelMapper::toShortDto).collect(Collectors.toList());
    }

    public HotelShortDto save(HotelCreateDto dto) {
        Hotel hotel = hotelRepository.save(hotelMapper.toEntity(dto));
        return hotelMapper.toShortDto(hotel);
    }

    public void addAmenities(Long hotelId, List<String> amenities) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found"));

        hotel.getAmenities().addAll(amenities);

        hotelRepository.save(hotel);
    }

    public HotelDto getHotelById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Hotel not found"));
        return hotelMapper.toDto(hotel);
    }

    public Map<String, Long> getHistogramData(String param) {
        if (!List.of("brand","city","country", "amenities").contains(param)) {
            throw new IllegalArgumentException("Invalid param: " + param);
        }

        return hotelRepository.getCountByParam(param);
    }
}
