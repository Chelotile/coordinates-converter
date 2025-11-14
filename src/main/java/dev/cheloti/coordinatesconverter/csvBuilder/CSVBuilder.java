package dev.cheloti.coordinatesconverter.csvBuilder;

import org.apache.commons.csv.CSVFormat;
import org.springframework.stereotype.Component;

@Component
public class CSVBuilder {

    private final String COMMA_DELIMITER = ",";

    public CSVFormat getWGS84Format() {

        String []  headers = {"id","latitude","longitude"};

        return CSVFormat.DEFAULT.builder()
                .setDelimiter(COMMA_DELIMITER).setHeader(headers).build();

    }

    public CSVFormat getUTMFormat() {
        String []  headers = {"id","Easting","Northing"};

        return CSVFormat.DEFAULT
                .builder().setDelimiter(COMMA_DELIMITER).setHeader(headers).build();
    }
}
