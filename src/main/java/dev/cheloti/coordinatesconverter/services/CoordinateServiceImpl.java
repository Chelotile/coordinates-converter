package dev.cheloti.coordinatesconverter.services;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import dev.cheloti.coordinatesconverter.transformer.UTMTransformer;
import dev.cheloti.coordinatesconverter.transformer.WGS84Transformer;
import dev.cheloti.coordinatesconverter.utilities.reader.UTMFileReader;
import dev.cheloti.coordinatesconverter.utilities.reader.WGS84FileReader;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CoordinateServiceImpl implements CoordinateService{


    private final UTMFileReader UTMFileReader;
    private final WGS84FileReader WGS84FileReader;


    private final UTMTransformer utmTransformer;
    private final WGS84Transformer wgs84Transformer;

    @Override
    public List<UTMCoordinates> getUTMCoordinates(MultipartFile file, int epsgCode) {

        var WGS4Coordinates = WGS84FileReader.readFile(file);

        return WGS4Coordinates.stream().map(
                WGS84Coordinate ->wgs84Transformer.transform(WGS84Coordinate,epsgCode)
        ).toList();
    }

    @Override
    public List<WGS84Coordinates> getWGS84Coordinates(MultipartFile file, int epsgCode) {

        var UTMCoordinates = UTMFileReader.readFile(file);

        return UTMCoordinates.stream().map(
                    UTMCoordinate->utmTransformer.transform(UTMCoordinate,epsgCode)).toList();

        }


}
