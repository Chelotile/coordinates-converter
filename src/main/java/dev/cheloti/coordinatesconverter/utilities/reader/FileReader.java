package dev.cheloti.coordinatesconverter.utilities.reader;

import org.springframework.web.multipart.MultipartFile;

public interface FileReader<T> {
    T readFile(MultipartFile file);
}
