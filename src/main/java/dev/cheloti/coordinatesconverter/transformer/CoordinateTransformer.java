package dev.cheloti.coordinatesconverter.transformer;

import org.opengis.referencing.operation.MathTransform;

public interface CoordinateTransformer<S,T> {
    T transform(S source, int epsgCode);
}
