package dev.cheloti.coordinatesconverter.utilities;

import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import org.apache.commons.csv.CSVParser;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WGS4UtilityCSV implements CSVCoordinateUtility<WGS84Coordinates> {

    @Override
    public List<WGS84Coordinates> getCoordinates(CSVParser csvParser) {

         return csvParser.getRecords().stream().map(
                s-> new WGS84Coordinates(
                        Integer.parseInt(s.get("id")),
                        Double.parseDouble(s.get("latitude")),
                        Double.parseDouble(s.get("longitude"))
                )

        ).toList();

    }

}
