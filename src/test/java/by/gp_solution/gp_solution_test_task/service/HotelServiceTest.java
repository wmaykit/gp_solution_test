package by.gp_solution.gp_solution_test_task.service;

import by.gp_solution.gp_solution_test_task.dto.HotelCreateDto;
import by.gp_solution.gp_solution_test_task.dto.HotelDto;
import by.gp_solution.gp_solution_test_task.dto.HotelShortDto;
import by.gp_solution.gp_solution_test_task.entity.Hotel;
import by.gp_solution.gp_solution_test_task.mapper.HotelMapper;
import by.gp_solution.gp_solution_test_task.repository.HotelRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private HotelService hotelService;

    @Test
    void shouldReturnHotelDtoWhenIdExists() {
        Long id = 1L;
        Hotel hotel = new Hotel();
        HotelDto dto = new HotelDto();

        when(hotelRepository.findById(id)).thenReturn(Optional.of(hotel));
        when(hotelMapper.toDto(hotel)).thenReturn(dto);

        HotelDto result = hotelService.getHotelById(id);

        assertThat(result).isNotNull();
        verify(hotelRepository).findById(id);
    }

    @Test
    void shouldThrowExceptionWhenHotelNotFound() {
        Long id = 99L;
        when(hotelRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> hotelService.getHotelById(id))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Hotel not found");
    }

    @Test
    void shouldAddAmenitiesToExistingHotel() {
        Long id = 1L;
        List<String> newAmenities = List.of("Gym", "Spa");
        Hotel hotel = new Hotel();
        hotel.setAmenities(new HashSet<>(List.of("WiFi"))); // Обязательно mutable list

        when(hotelRepository.findById(id)).thenReturn(Optional.of(hotel));

        hotelService.addAmenities(id, newAmenities);

        assertThat(hotel.getAmenities()).contains("WiFi", "Gym", "Spa");
        verify(hotelRepository).save(hotel);
    }

    @Test
    void shouldThrowExceptionWhenAddingAmenitiesToNonExistentHotel() {
        Long hotelId = 99L;
        List<String> amenitiesToAdd = List.of("Gym", "Spa");

        when(hotelRepository.findById(hotelId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> hotelService.addAmenities(hotelId, amenitiesToAdd))
                .as("Should throw EntityNotFoundException when the hotel ID is not found in the database")
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Hotel not found");

        verify(hotelRepository, never()).save(any(Hotel.class));
    }

    @Test
    void shouldReturnHistogramWhenParamIsValid() {
        String param = "brand";
        Map<String, Long> expectedStats = Map.of("Hilton", 1L);
        when(hotelRepository.getCountByParam(param)).thenReturn(expectedStats);

        Map<String, Long> result = hotelService.getHistogramData(param);

        assertThat(result).isEqualTo(expectedStats);
    }

    @Test
    void shouldThrowExceptionWhenHistogramParamIsInvalid() {
        String invalidParam = "unknown_field";

        assertThatThrownBy(() -> hotelService.getHistogramData(invalidParam))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid param");

        verifyNoInteractions(hotelRepository);
    }

    @Test
    void shouldSaveHotelAndReturnShortDto() {
        HotelCreateDto createDto = new HotelCreateDto();
        Hotel hotel = new Hotel();
        Hotel savedHotel = new Hotel();
        HotelShortDto shortDto = new HotelShortDto();

        when(hotelMapper.toEntity(createDto)).thenReturn(hotel);
        when(hotelRepository.save(hotel)).thenReturn(savedHotel);
        when(hotelMapper.toShortDto(savedHotel)).thenReturn(shortDto);

        HotelShortDto result = hotelService.save(createDto);

        assertThat(result).isEqualTo(shortDto);
        verify(hotelRepository).save(any(Hotel.class));
    }
}