package dev.cheloti.coordinatesconverter.utilities;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVParser;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
@Slf4j
public class UTMUtilityCSV implements CSVCoordinateUtility<UTMCoordinates> {


    @Override
    public List<UTMCoordinates> getCoordinates(CSVParser csvParser) {

        return  csvParser.getRecords().stream().map(
                s->new UTMCoordinates(
                        Integer.parseInt(s.get("id")),
                        Double.parseDouble(s.get("Easting")),
                        Double.parseDouble(s.get("Northing"))
                )
        ).toList();
    }

}
