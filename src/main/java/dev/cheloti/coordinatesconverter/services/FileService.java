package dev.cheloti.coordinatesconverter.services;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {
    byte[] getUTM(MultipartFile file, int epsgCode);
    byte[] getWGS4(MultipartFile file, int epsgCode);
}
