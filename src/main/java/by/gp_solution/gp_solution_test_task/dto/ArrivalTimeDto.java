package by.gp_solution.gp_solution_test_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Information about hotel check-in and check-out times")
public class ArrivalTimeDto {

    @NotBlank(message = "Check-in time is required")
    @Schema(description = "Check-in time", example = "14:00", requiredMode = Schema.RequiredMode.REQUIRED)
    private String checkIn;

    @Schema(description = "Check-out time", example = "12:00", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String checkOut;
}
