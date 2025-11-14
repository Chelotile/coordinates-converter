package dev.cheloti.coordinatesconverter.controller;

import dev.cheloti.coordinatesconverter.domains.Response;
import dev.cheloti.coordinatesconverter.services.CoordinateService;
import dev.cheloti.coordinatesconverter.services.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/toUTM")
    public ResponseEntity<?> toUTM(@RequestPart MultipartFile file, @RequestParam int code) {

        var data = fileService.getUTM(file, code);

        var filename = "UTMCoordinates";

        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename + ".csv")
                .contentType(MediaType.parseMediaType("file/csv")).
                body(data);
    }

    @PostMapping("/toWGS")
    public ResponseEntity<?> toWGS4(@RequestPart MultipartFile file, @RequestParam int code) {

        var data = fileService.getWGS4(file, code);

        var filename = "WGSCoordinates";

        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename + ".csv")
                .contentType(MediaType.parseMediaType("file/csv")).
                body(data);

    }
}
