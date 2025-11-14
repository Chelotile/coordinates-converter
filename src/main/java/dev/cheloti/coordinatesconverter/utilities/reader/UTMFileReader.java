package dev.cheloti.coordinatesconverter.utilities.reader;

import dev.cheloti.coordinatesconverter.csvBuilder.CSVBuilder;
import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.exceptions.CSVReaderException;
import dev.cheloti.coordinatesconverter.utilities.UTMUtilityCSV;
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
public class UTMFileReader implements FileReader<List<UTMCoordinates>> {

    private final CSVBuilder csvBuilder;
    private final UTMUtilityCSV utmUtility;


    @Override
    public List<UTMCoordinates> readFile(MultipartFile file) {

        try {
            var data = new BufferedReader(new InputStreamReader(file.getInputStream()));

            var UTMFormat = csvBuilder.getUTMFormat();

            var parser = new  CSVParser(data,UTMFormat.withFirstRecordAsHeader());

            return utmUtility.getCoordinates(parser);

        } catch (IOException e) {
            throw new CSVReaderException(String.format("Error reading file %s", file.getOriginalFilename()));
        }
    }

}
