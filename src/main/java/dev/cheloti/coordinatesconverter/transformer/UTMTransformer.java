package dev.cheloti.coordinatesconverter.transformer;

import dev.cheloti.coordinatesconverter.domains.UTMCoordinates;
import dev.cheloti.coordinatesconverter.domains.WGS84Coordinates;
import dev.cheloti.coordinatesconverter.exceptions.CoordinatesTransformationException;
import dev.cheloti.coordinatesconverter.transformer.crsprovider.UTMToWGS84Provider;
import lombok.RequiredArgsConstructor;
import org.apache.sis.geometry.DirectPosition2D;
import org.opengis.geometry.DirectPosition;
import org.opengis.referencing.operation.TransformException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UTMTransformer implements  CoordinateTransformer<UTMCoordinates, WGS84Coordinates> {
    private final UTMToWGS84Provider utmToWGS84Provider;

    @Override
    public WGS84Coordinates transform(UTMCoordinates source, int epsgCode) {
        try {
            DirectPosition sourcePos = new DirectPosition2D(source.getEasting(), source.getNorthing());

            var toWGS = utmToWGS84Provider.getSourceCRS(epsgCode);
            DirectPosition targetPos = toWGS.transform(sourcePos,null);

            return new WGS84Coordinates(source.getId(),targetPos.getOrdinate(0),targetPos.getOrdinate(1));
        } catch (TransformException e) {
            throw new CoordinatesTransformationException("Failed to transform from UTMCoordinates to WGS84Coordinates");
        }
    }
}
