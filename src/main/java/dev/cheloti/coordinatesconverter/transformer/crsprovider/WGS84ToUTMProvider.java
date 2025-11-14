package dev.cheloti.coordinatesconverter.transformer.crsprovider;

import dev.cheloti.coordinatesconverter.exceptions.CoordinatesTransformationException;
import org.apache.sis.referencing.CRS;
import org.apache.sis.referencing.CommonCRS;
import org.opengis.referencing.operation.MathTransform;
import org.opengis.util.FactoryException;
import org.springframework.stereotype.Component;

@Component
public class WGS84ToUTMProvider implements TransformationProvider {
    @Override
    public MathTransform getSourceCRS(int epsg) {
        try {
            var sourceCRS = CommonCRS.WGS84.geographic();
            var targetCRS = CRS.forCode(String.format("EPSG:%d", epsg));
            return CRS.findOperation(sourceCRS,targetCRS,null).getMathTransform();
        } catch (FactoryException e) {
            throw new CoordinatesTransformationException("Failed to render WGS84 CRS");
        }
    }

}
