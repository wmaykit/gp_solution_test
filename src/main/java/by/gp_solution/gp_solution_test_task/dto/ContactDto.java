package by.gp_solution.gp_solution_test_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Contact information for the hotel")
public class ContactDto {

    @NotBlank(message = "Phone number is required")
    @Schema(
            description = "Phone number in international format",
            example = "+375-17-309-80-00",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String phone;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Schema(
            description = "Official contact email address",
            example = "minsk.info@hilton.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String email;
}