package by.gp_solution.gp_solution_test_task.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Sql("/data-test.sql")
class SearchControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldFindHotelsByCity() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("city", "Minsk"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].address").value("9 Pobediteley Ave, Minsk, 220004, Belarus"))
                .andExpect(jsonPath("$[1].address").value("15 Dzerzhinsky Ave, Minsk, 220036, Belarus"));
    }

    @Test
    void shouldFindHotelByNamePart() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("name", "Hilton"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("DoubleTree by Hilton"));
    }

    @Test
    void shouldFindHotelsByAmenities() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("amenities", "WiFi", "Pool"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("DoubleTree by Hilton"));
    }

    @Test
    void shouldCombineMultipleFilters() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("brand", "Marriott")
                        .param("city", "Minsk"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Renaissance Minsk"));
    }

    @Test
    void shouldReturnEmptyListWhenNothingMatches() throws Exception {
        mockMvc.perform(get("/property-view/search")
                        .param("city", "NonExistentCity"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void shouldReturnAllHotelsWhenNoParamsProvided() throws Exception {
        mockMvc.perform(get("/property-view/search"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }
}