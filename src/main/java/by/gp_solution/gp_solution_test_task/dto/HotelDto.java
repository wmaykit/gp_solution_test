package by.gp_solution.gp_solution_test_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Detailed information about a hotel, including all attributes and amenities")
public class HotelDto {

    @Schema(description = "Unique identifier of the hotel", example = "1")
    private Long id;

    @Schema(description = "Full name of the hotel", example = "DoubleTree by Hilton")
    private String name;

    @Schema(description = "Detailed text describing the hotel's features and history",
            example = "A luxury hotel located in the historic center of Grodno.")
    private String description;

    @Schema(description = "The hotel chain or brand name", example = "Hilton")
    private String brand;

    @Schema(description = "Full physical address details")
    private AddressDto address;

    @Schema(description = "Contact information including phone and email")
    private ContactDto contacts;

    @Schema(description = "Scheduled check-in and check-out times")
    private ArrivalTimeDto arrivalTime;

    @Schema(description = "List of available amenities and services",
            example = "[\"WiFi\", \"Pool\", \"Gym\"]")
    private List<String> amenities;
}