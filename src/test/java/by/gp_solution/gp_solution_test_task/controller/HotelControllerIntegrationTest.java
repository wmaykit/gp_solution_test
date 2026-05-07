package by.gp_solution.gp_solution_test_task.controller;
import by.gp_solution.gp_solution_test_task.dto.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Sql("/data-test.sql")
class HotelControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnAllHotels() throws Exception {
        mockMvc.perform(get("/property-view/hotels"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].name").value("DoubleTree by Hilton"))
                .andExpect(jsonPath("$[1].name").value("Renaissance Minsk"))
                .andExpect(jsonPath("$[2].name").value("City Hotel Gomel"));
    }

    @Test
    void shouldGetHotelByIdWithAmenities() throws Exception {
        mockMvc.perform(get("/property-view/hotels/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("DoubleTree by Hilton"))
                .andExpect(jsonPath("$.amenities", hasItems("WiFi", "Pool")));
    }

    @Test
    void shouldReturn404WhenHotelNotFound() throws Exception {
        mockMvc.perform(get("/property-view/hotels/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldCreateHotelSuccessfully() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("New Hotel");
        createDto.setBrand("New Brand");
        createDto.setDescription("Description 1");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");
        createDto.getArrivalTime().setCheckOut("12:00");

        String responseJson = mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("New Hotel"))
                .andReturn() // Завершаем цепочку ожиданий и возвращаем результат
                .getResponse()
                .getContentAsString();

        HotelShortDto createdHotel = objectMapper.readValue(responseJson, HotelShortDto.class);

        mockMvc.perform(get("/property-view/hotels/" + createdHotel.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("New Hotel"));
    }

    @Test
    void shouldCreateHotelSuccessfullyWithoutOptionalParams() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("New Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        String responseJson = mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("New Hotel"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        HotelShortDto createdHotel = objectMapper.readValue(responseJson, HotelShortDto.class);

        mockMvc.perform(get("/property-view/hotels/" + createdHotel.getId()))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("New Hotel"));
    }

    @Test
    void shouldReturnBadRequestWithoutName() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutBrand() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldThrowErrorWithoutHouseNumber() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutCity() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutCountry() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutStreet() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutPostCode() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutPhone() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutEmail() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithoutCheckIn() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("invalid_email");
        createDto.setArrivalTime(new ArrivalTimeDto());
        createDto.getArrivalTime().setCheckIn("14:00");

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWithInvalidEmail() throws Exception {
        HotelCreateDto createDto = new HotelCreateDto();
        createDto.setName("Invalid Hotel");
        createDto.setBrand("New Brand");
        createDto.setAddress(new AddressDto());
        createDto.getAddress().setHouseNumber(9);
        createDto.getAddress().setCity("Gomel");
        createDto.getAddress().setCountry("Belarus");
        createDto.getAddress().setStreet("Pobediteley Avenue");
        createDto.getAddress().setPostCode("220004");
        createDto.setContacts(new ContactDto());
        createDto.getContacts().setPhone("+375 17 309-80-00");
        createDto.getContacts().setEmail("new.hotel@new_brand.com");
        createDto.setArrivalTime(new ArrivalTimeDto());

        mockMvc.perform(post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createDto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldAddAmenitiesToExistingHotel() throws Exception {
        List<String> newAmenities = List.of("Sky Bar", "Gym");

        mockMvc.perform(post("/property-view/hotels/1/amenities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newAmenities)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/property-view/hotels/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amenities", hasSize(4)))
                .andExpect(jsonPath("$.amenities", hasItems("WiFi", "Pool", "Sky Bar", "Gym")));
    }



    @Test
    void shouldReturn404WhenAddAmenitiesNotExistingHotel() throws Exception {
        List<String> newAmenities = List.of("Sky Bar", "Gym");

        mockMvc.perform(post("/property-view/hotels/999/amenities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newAmenities)))
                .andExpect(status().isNotFound());
    }
}