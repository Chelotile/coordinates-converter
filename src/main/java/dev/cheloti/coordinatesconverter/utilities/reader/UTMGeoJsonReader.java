package dev.cheloti.coordinatesconverter.utilities.reader;

import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Geometry;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.wololo.jts2geojson.GeoJSONReader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Component
@RequiredArgsConstructor
public class UTMGeoJsonReader implements FileReader<Geometry> {

    private final GeoJSONReader reader;

    @Override
    public Geometry readFile(MultipartFile file) {
        try {
            var data = new BufferedReader(new InputStreamReader(file.getInputStream()));
            return reader.read(data.toString());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
