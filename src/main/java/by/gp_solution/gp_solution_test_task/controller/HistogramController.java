package by.gp_solution.gp_solution_test_task.controller;

import by.gp_solution.gp_solution_test_task.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/histogram")
@RequiredArgsConstructor
@Tag(name = "Statistics Controller", description = "Endpoints for retrieving statistical and distribution data")
public class HistogramController {

    private final HotelService hotelService;

    @GetMapping("/{param}")
    @Operation(
            summary = "Get histogram data by parameter",
            description = "Returns a distribution map where the key is the attribute value (e.g., 'Minsk') and the value is the count of hotels."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved histogram data",
            content = @Content(schema = @Schema(example = "{\"Minsk\": 2, \"Gomel\": 1}"))
    )
    @ApiResponse(responseCode = "400", description = "Invalid parameter provided")
    public Map<String, Long> getHistogram(
            @Parameter(
                    description = "The grouping parameter. Supported values: city, brand, country, amenities",
                    example = "city"
            )
            @PathVariable String param) {
        return hotelService.getHistogramData(param);
    }
}
