package by.gp_solution.gp_solution_test_task.repository;

import by.gp_solution.gp_solution_test_task.entity.Hotel;
import by.gp_solution.gp_solution_test_task.specification.HotelSpecs;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@DataJpaTest
@Sql("/data-test.sql")
class HotelRepositoryTest {

    @Autowired
    private HotelRepository hotelRepository;

    @Test
    void shouldFilterByCityAndMultipleAmenities() {
        var spec = HotelSpecs.withFilters(null, null, "Minsk", null, List.of("WiFi", "Pool"));

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results).hasSize(1);
        assertThat(results.getFirst().getName()).isEqualTo("DoubleTree by Hilton");
    }

    @Test
    void shouldReturnAllHotelsInCityRegardlessOfCase() {
        var city = "minsk";
        var spec = HotelSpecs.withFilters(null, null, city, null, null);

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("Should find all hotels located in %s", city)
                .hasSize(2);

        assertThat(results)
                .extracting(Hotel::getName)
                .containsExactlyInAnyOrder("DoubleTree by Hilton", "Renaissance Minsk");
    }

    @Test
    void shouldReturnEmptyListWhenNoHotelMatchesAllAmenities() {
        var requestedAmenities = List.of("WiFi", "Pool", "Gym");
        var spec = HotelSpecs.withFilters(null, null, null, null, requestedAmenities);

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("The result list should be empty because no hotel matches the full set of required amenities (WiFi, Pool, and Gym)")
                .hasSize(0);
    }

    @Test
    void shouldReturnSpecificHotelWhenAllFiltersMatch() {
        var name = "DoubleTree by Hilton";
        var brand = "Hilton";
        var city = "Minsk";
        var country = "Belarus";
        var amenities = List.of("WiFi", "Pool");

        var spec = HotelSpecs.withFilters(name, brand, city, country, amenities);

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("Should find exactly one hotel matching all criteria")
                .hasSize(1);

        assertThat(results.getFirst().getId())
                .as("The found hotel ID should be 1")
                .isEqualTo(1L);

        assertThat(results.getFirst().getName())
                .as("The hotel name should match the search criteria")
                .isEqualTo(name);
    }

    @Test
    void shouldReturnHotelWhenFiltersMatchCaseInsensitive() {
        var name = "doubletree by hilton";
        var brand = "hilton";
        var city = "minsk";
        var country = "belarus";
        var amenities = List.of("wifi", "pool");

        var spec = HotelSpecs.withFilters(name, brand, city, country, amenities);

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("Should find exactly one hotel matching case-insensitive criteria")
                .hasSize(1);

        assertThat(results.getFirst())
                .returns(1L, Hotel::getId)
                .satisfies(hotel -> assertThat(hotel.getName()).isEqualToIgnoringCase(name))
                .satisfies(hotel -> assertThat(hotel.getBrand()).isEqualToIgnoringCase(brand));
    }

    @Test
    void shouldReturnEmptyListWhenBrandDoesNotExistInCity() {
        var brand = "Hyatt";
        var city = "Minsk";
        var spec = HotelSpecs.withFilters(null, brand, city, null, null);

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("Should return empty list because there is no %s brand in %s", brand, city)
                .isEmpty();
    }

    @Test
    void shouldReturnAllHotelsWhenAllFiltersAreNull() {
        var spec = HotelSpecs.withFilters(null, null, null, null, null);

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("Should return all 2 hotels from data-test.sql when no filters applied")
                .hasSize(3)
                .extracting(Hotel::getName)
                .containsExactlyInAnyOrder("DoubleTree by Hilton", "Renaissance Minsk", "City Hotel Gomel");
    }

    @Test
    void shouldReturnEmptyListWhenHotelMatchesLocationButLacksRequiredAmenity() {
        var spec = HotelSpecs.withFilters(null, "Hilton", "Minsk", null, List.of("Gym"));

        List<Hotel> results = hotelRepository.findAll(spec);

        assertThat(results)
                .as("Should be empty because Hilton in Minsk does not have a Gym")
                .isEmpty();
    }

    @Test
    void shouldReturnHistogramByBrand() {
        Map<String, Long> stats = hotelRepository.getCountByParam("brand");

        assertThat(stats)
                .as("Histogram by brand should contain Hilton and Marriott and Local with 1 hotel each")
                .hasSize(3)
                .containsEntry("Hilton", 1L)
                .containsEntry("Local", 1L)
                .containsEntry("Marriott", 1L);
    }

    @Test
    void shouldReturnHistogramByCityUsingNestedAddressPath() {
        Map<String, Long> stats = hotelRepository.getCountByParam("city");

        assertThat(stats)
                .as("Histogram by city should show 2 hotels for Minsk and 1 Gomel")
                .hasSize(2)
                .containsEntry("Minsk", 2L)
                .containsEntry("Gomel", 1L);
    }

    @Test
    void shouldReturnHistogramByCountry() {
        String param = "country";

        Map<String, Long> stats = hotelRepository.getCountByParam(param);

        assertThat(stats)
                .as("Histogram by country should show 3 hotels for Belarus")
                .hasSize(1)
                .containsEntry("Belarus", 3L);
    }

    @Test
    void shouldReturnHistogramByAmenitiesWithJoin() {
        Map<String, Long> stats = hotelRepository.getCountByParam("amenities");

        assertThat(stats)
                .as("Histogram by amenities should count occurrences correctly")
                .hasSize(3)
                .containsEntry("WiFi", 2L)
                .containsEntry("Pool", 1L)
                .containsEntry("Gym", 1L);
    }

    @Test
    void shouldThrowExceptionWhenParamDoesNotExist() {
        assertThatThrownBy(() -> hotelRepository.getCountByParam("invalid_field"))
                .as("Querying by a non-existent field should throw an exception")
                .isInstanceOf(Exception.class);
    }
}
