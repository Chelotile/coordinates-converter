package dev.cheloti.coordinatesconverter.domains;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UTMCoordinates {
    @NotNull(message = "id should not be null")
    private Integer id;
    @Positive(message = "easting should be positive")
    private Double Easting;
    private Double Northing;
}
