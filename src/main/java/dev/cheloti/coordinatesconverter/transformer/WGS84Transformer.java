package dev.cheloti.coordinatesconverter.transformer;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import dev.cheloti.coordinatesconverter.exceptions.CoordinatesTransformationException;
import dev.cheloti.coordinatesconverter.transformer.crsprovider.WGS84ToUTMProvider;
import lombok.RequiredArgsConstructor;
import org.apache.sis.geometry.DirectPosition2D;
import org.opengis.geometry.DirectPosition;
import org.opengis.referencing.operation.TransformException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor

public class WGS84Transformer implements CoordinateTransformer<WGS84Coordinates, UTMCoordinates> {

    private final WGS84ToUTMProvider wgs84ToUTMProvider;;

    @Override
    public UTMCoordinates transform(WGS84Coordinates source, int epsgCode) {
        try {
            DirectPosition sourcePos = new DirectPosition2D(source.getLatitude(), source.getLongitude());

            var toUtm = wgs84ToUTMProvider.getSourceCRS(epsgCode);

            DirectPosition targetPos = toUtm.transform(sourcePos, null);

            return new UTMCoordinates(source.getId(), targetPos.getOrdinate(0),  targetPos.getOrdinate(1));
        } catch (TransformException e) {
            throw new CoordinatesTransformationException("Failed to transform from WGS84Coordinates to UTMCoordinates");
        }


    }
}
