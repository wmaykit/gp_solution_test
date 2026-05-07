package by.gp_solution.gp_solution_test_task.controller;

import by.gp_solution.gp_solution_test_task.dto.HotelShortDto;
import by.gp_solution.gp_solution_test_task.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
@Tag(name = "Search Controller", description = "Endpoints for filtering hotels using multiple criteria")
public class SearchController {

    private final HotelService hotelService;

    @GetMapping
    @Operation(
            summary = "Search hotels with filters",
            description = "Performs a flexible search for hotels. All parameters are optional and act as filters (AND logic)."
    )
    public List<HotelShortDto> search(
            @Parameter(description = "Filter by hotel name (partial match)")
            @RequestParam(required = false) String name,

            @Parameter(description = "Filter by brand name")
            @RequestParam(required = false) String brand,

            @Parameter(description = "Filter by city location")
            @RequestParam(required = false) String city,

            @Parameter(description = "Filter by country")
            @RequestParam(required = false) String country,

            @Parameter(description = "List of required amenities (e.g., WiFi, Pool)")
            @RequestParam(required = false) List<String> amenities
    ) {
        return hotelService.searchHotels(name, brand, city, country, amenities);
    }
}