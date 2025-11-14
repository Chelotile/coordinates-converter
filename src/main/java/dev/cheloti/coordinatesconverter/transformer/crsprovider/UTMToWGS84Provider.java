package dev.cheloti.coordinatesconverter.transformer.crsprovider;

import dev.cheloti.coordinatesconverter.exceptions.CoordinatesTransformationException;
import org.apache.sis.referencing.CRS;
import org.apache.sis.referencing.CommonCRS;
import org.opengis.referencing.operation.MathTransform;
import org.opengis.util.FactoryException;
import org.springframework.stereotype.Component;

@Component
public class UTMToWGS84Provider implements TransformationProvider {
    @Override
    public MathTransform getSourceCRS(int epsg) {
        try {
            var sourceCRS = CRS.forCode(String.format("EPSG:%d", epsg));
            var targetCRS = CommonCRS.WGS84.geographic();
            return CRS.findOperation(sourceCRS,targetCRS,null).getMathTransform();
        } catch (FactoryException e) {
            throw new CoordinatesTransformationException("Error transforming UTM CRS");
        }
    }
}
