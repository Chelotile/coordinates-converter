package dev.cheloti.coordinatesconverter.domains;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WGS84Coordinates {
    private Integer id;
    private Double latitude;
    private Double longitude;
}
