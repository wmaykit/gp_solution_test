package by.gp_solution.gp_solution_test_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data transfer object for creating a new hotel")
public class HotelCreateDto {

    @NotBlank(message = "Hotel name is required")
    @Schema(description = "Hotel name", example = "DoubleTree by Hilton", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "Detailed description of the hotel", example = "A luxury hotel in the heart of the city", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String description;

    @NotBlank(message = "Brand is required")
    @Schema(description = "Hotel brand", example = "Hilton", requiredMode = Schema.RequiredMode.REQUIRED)
    private String brand;

    @Valid
    @NotNull(message = "Address information is required")
    @Schema(description = "Address information", requiredMode = Schema.RequiredMode.REQUIRED)
    private AddressDto address;

    @Valid
    @NotNull(message = "Contact information is required")
    @Schema(description = "Contact details", requiredMode = Schema.RequiredMode.REQUIRED)
    private ContactDto contacts;

    @Valid
    @NotNull(message = "Arrival time information is required")
    @Schema(description = "Arrival time info (Check-in/Check-out)", requiredMode = Schema.RequiredMode.REQUIRED)
    private ArrivalTimeDto arrivalTime;
}
