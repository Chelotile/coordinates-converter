package dev.cheloti.coordinatesconverter.utilities;

import org.apache.commons.csv.CSVParser;

import java.util.List;

public interface CSVCoordinateUtility<T> {
    List<T> getCoordinates(CSVParser csvParser);

}
