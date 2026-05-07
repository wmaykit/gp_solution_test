package by.gp_solution.gp_solution_test_task.mapper;

import by.gp_solution.gp_solution_test_task.dto.*;
import by.gp_solution.gp_solution_test_task.entity.Address;
import by.gp_solution.gp_solution_test_task.entity.ArrivalTime;
import by.gp_solution.gp_solution_test_task.entity.Contacts;
import by.gp_solution.gp_solution_test_task.entity.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HotelMapper {

    @Mapping(source = "address", target = "address")
    @Mapping(source = "contacts", target = "contacts")
    @Mapping(source = "arrivalTime", target = "arrivalTime")
    HotelDto toDto(Hotel hotel);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "phone", source = "contacts.phone")
    @Mapping(target = "address", expression = "java(formatAddress(hotel))")
    HotelShortDto toShortDto(Hotel hotel);

    @Mapping(target = "id", ignore = true)
    Hotel toEntity(HotelCreateDto dto);

    Address toAddress(AddressDto dto);

    Contacts toContacts(ContactDto dto);

    ArrivalTime toArrivalTime(ArrivalTimeDto dto);

    default String formatAddress(Hotel hotel) {
        if (hotel == null || hotel.getAddress() == null) {
            return null;
        }
        var addr = hotel.getAddress();
        return String.format("%d %s, %s, %s, %s",
                addr.getHouseNumber(),
                addr.getStreet(),
                addr.getCity(),
                addr.getPostCode(),
                addr.getCountry());
    }
}
