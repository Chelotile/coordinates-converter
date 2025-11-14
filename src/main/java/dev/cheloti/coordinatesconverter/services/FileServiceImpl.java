package dev.cheloti.coordinatesconverter.services;

import dev.cheloti.coordinatesconverter.utilities.printer.FilePrinter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {
    private final CoordinateService coordinateService;
    private final FilePrinter  filePrinter;

    @Override
    public byte[] getUTM(MultipartFile file, int epsgCode) {
        var data = coordinateService.getUTMCoordinates(file, epsgCode);
        return filePrinter.toUTMCSVFile(data);
    }

    @Override
    public byte[] getWGS4(MultipartFile file, int epsgCode) {
        var  data = coordinateService.getWGS84Coordinates(file, epsgCode);
        return filePrinter.toWGS84CSVFile(data);
    }
}
