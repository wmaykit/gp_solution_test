package by.gp_solution.gp_solution_test_task.controller;

import by.gp_solution.gp_solution_test_task.dto.HotelCreateDto;
import by.gp_solution.gp_solution_test_task.dto.HotelDto;
import by.gp_solution.gp_solution_test_task.dto.HotelShortDto;
import by.gp_solution.gp_solution_test_task.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequiredArgsConstructor
@RequestMapping("hotels")
@Tag(name = "Hotels", description = "Operations related to hotel management")
public class HotelController {
    private final HotelService hotelService;

    @GetMapping
    @Operation(summary = "Get list of all hotels",
            description = "Returns a simplified list of all hotels including their ID, name, address, and contact info.")
    public List<HotelShortDto> getAllHotelsShortInfo() {
        return hotelService.getAllHotelsShortInfo();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get detailed hotel info",
            description = "Returns full details of a specific hotel including amenities and arrival/departure times.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Hotel found"),
            @ApiResponse(responseCode = "404", description = "Hotel with the given ID does not exist")
    })
    public HotelDto getHotelById(@Parameter(description = "Unique identifier of the hotel") @PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new hotel",
            description = "Validates and saves a new hotel record to the system.")
    @ApiResponse(responseCode = "201", description = "Hotel successfully created")
    public ResponseEntity<HotelShortDto> createHotel(@Valid @RequestBody HotelCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.save(dto));
    }

    @PostMapping("/{id}/amenities")
    @Operation(summary = "Add amenities to a hotel",
            description = "Appends a list of strings (amenities) to an existing hotel. Only unique items will be stored.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Amenities successfully added"),
            @ApiResponse(responseCode = "404", description = "Hotel not found")
    })
    public ResponseEntity<Void> addAmenitiesToHotel(
            @Parameter(description = "ID of the hotel to update") @PathVariable Long id,
            @RequestBody List<String> amenities) {
        hotelService.addAmenities(id, amenities);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

