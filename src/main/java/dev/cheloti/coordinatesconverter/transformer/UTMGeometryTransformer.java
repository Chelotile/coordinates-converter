package dev.cheloti.coordinatesconverter.transformer;

import dev.cheloti.coordinatesconverter.transformer.crsprovider.UTMToWGS84Provider;
import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Geometry;
import org.opengis.referencing.operation.MathTransform;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class UTMGeometryTransformer implements CoordinateTransformer<Geometry, Geometry> {

    private final UTMToWGS84Provider utmToWGS84Provider;
    @Override
    public Geometry transform(Geometry source, int epsgCode) {

        var crs = utmToWGS84Provider.getSourceCRS(epsgCode);

//        MathTransform data = crs.transform(null);

        return null;
    }
}
