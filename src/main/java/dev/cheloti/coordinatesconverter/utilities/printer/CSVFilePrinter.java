package dev.cheloti.coordinatesconverter.utilities.printer;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;

import java.util.List;

public interface CSVFilePrinter<T> {
    T toUTMCSVFile(List<UTMCoordinates> coords);
    T toWGS84CSVFile(List<WGS84Coordinates> coords);
}
