package dev.cheloti.coordinatesconverter.transformer.crsprovider;

import org.opengis.referencing.operation.MathTransform;

public interface TransformationProvider {

    MathTransform  getSourceCRS(int epsg);

}
