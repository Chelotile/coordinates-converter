package dev.cheloti.coordinatesconverter.utilities.reader;

import dev.cheloti.coordinatesconverter.csvBuilder.CSVBuilder;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import dev.cheloti.coordinatesconverter.utilities.WGS4UtilityCSV;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVParser;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
@Component
@RequiredArgsConstructor

public class WGS84FileReader implements FileReader<List<WGS84Coordinates>> {
    private final CSVBuilder csvBuilder;
    private final WGS4UtilityCSV wgs4utility;

    @Override
    public List<WGS84Coordinates> readFile(MultipartFile file) {

        try {
            var data = new BufferedReader(new InputStreamReader(file.getInputStream()));
            var csvFormat = csvBuilder.getWGS84Format();
            var parser = new CSVParser(data, csvFormat.withFirstRecordAsHeader());

            return wgs4utility.getCoordinates(parser);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
