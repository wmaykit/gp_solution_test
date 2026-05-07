package by.gp_solution.gp_solution_test_task.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Summary information about a hotel for list views and search results")
public class HotelShortDto {

    @Schema(description = "Unique identifier of the hotel", example = "1")
    private Long id;

    @Schema(description = "Hotel name", example = "DoubleTree by Hilton")
    private String name;

    @Schema(description = "Brief description or snippet of the hotel features",
            example = "A luxury hotel in the heart of Grodno.")
    private String description;

    @Schema(description = "Full address formatted as a single string",
            example = "9 Pobediteley Ave, Minsk, 220004, Belarus")
    private String address;

    @Schema(description = "Primary contact phone number", example = "+375-17-309-80-00")
    private String phone;
}