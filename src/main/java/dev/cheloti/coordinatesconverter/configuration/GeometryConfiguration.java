package dev.cheloti.coordinatesconverter.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.wololo.jts2geojson.GeoJSONReader;

@Configuration
public class GeometryConfiguration {

    @Bean
    public GeoJSONReader  geoJSONReader(){
        return new GeoJSONReader();
    }
}
