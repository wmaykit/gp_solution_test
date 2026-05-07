package by.gp_solution.gp_solution_test_task.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Sql("/data-test.sql")
class HistogramControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnCityHistogram() throws Exception {
        mockMvc.perform(get("/property-view/histogram/city"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.Minsk", is(2)))
                .andExpect(jsonPath("$.Gomel", is(1)));
    }

    @Test
    void shouldReturnAmenitiesHistogram() throws Exception {
        mockMvc.perform(get("/property-view/histogram/amenities"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.WiFi", is(2)))
                .andExpect(jsonPath("$.Pool", is(1)))
                .andExpect(jsonPath("$.Gym", is(1)));
    }

    @Test
    void shouldReturnBrandHistogram() throws Exception {
        mockMvc.perform(get("/property-view/histogram/brand"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Hilton", is(1)))
                .andExpect(jsonPath("$.Marriott", is(1)));
    }

    @Test
    void shouldReturnCountryHistogram() throws Exception {
        mockMvc.perform(get("/property-view/histogram/country"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.Belarus", is(3)));
    }

    @Test
    void shouldReturn400Or500IfParamIsInvalidAndExceptionThrown() throws Exception {
        mockMvc.perform(get("/property-view/histogram/invalid-param-name"))
                .andExpect(status().isBadRequest());
    }
}