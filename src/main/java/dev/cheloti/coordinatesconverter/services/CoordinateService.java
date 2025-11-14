package dev.cheloti.coordinatesconverter.services;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CoordinateService {
    List<UTMCoordinates> getUTMCoordinates(MultipartFile file, int epsgCode);
    List<WGS84Coordinates> getWGS84Coordinates(MultipartFile file, int  epsgCode);
}
