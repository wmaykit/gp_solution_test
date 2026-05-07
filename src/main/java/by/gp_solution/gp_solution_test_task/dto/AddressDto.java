package by.gp_solution.gp_solution_test_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Physical address details of the hotel")
public class AddressDto {

    @NotNull(message = "House number is required")
    @Schema(
            description = "Building or house number",
            example = "9",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer houseNumber;

    @NotBlank(message = "Street is required")
    @Schema(
            description = "Street name",
            example = "Pobediteley Ave",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String street;

    @NotBlank(message = "City is required")
    @Schema(
            description = "City where the hotel is located",
            example = "Minsk",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String city;

    @NotBlank(message = "Country is required")
    @Schema(
            description = "Country name",
            example = "Belarus",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String country;

    @NotBlank(message = "Post code is required")
    @Schema(
            description = "Postal or ZIP code",
            example = "220004",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String postCode;
}