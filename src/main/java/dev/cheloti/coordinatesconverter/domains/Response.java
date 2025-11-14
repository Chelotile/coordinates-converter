package dev.cheloti.coordinatesconverter.domains;

import org.springframework.http.HttpStatus;

import java.util.Map;

public record Response(
        String message,
        HttpStatus status,
        Integer code,
        Map<?,?> data
) {
}
