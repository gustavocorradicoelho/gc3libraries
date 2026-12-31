package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.*;

import java.util.Arrays;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PolygonUtils {

    private static final GeometryFactory factory = new GeometryFactory();

    /**
     * forçar o fechamento de um poligono caso seja válido, colocando o último ponto igual ao primeiro
     * @param coordinates
     * @return
     */
    public static Geometry createGeometry(Coordinate[] coordinates) {
        if (coordinates == null || coordinates.length == 0) {
            throw new IllegalArgumentException("Coordinates must not be null or empty");
        }
        if (coordinates.length <= 2) {
            throw new IllegalArgumentException("Coordinates must have at least 3 points");
        }
        Coordinate[] closedCoordinates = closingCoordinatesForPolygon(coordinates);
        Geometry polygon = factory.createPolygon(closedCoordinates);
        if (!polygon.isValid()) {
            throw new IllegalArgumentException("Polygon is not valid");
        }
        return polygon;
    }

    private static Coordinate[] closingCoordinatesForPolygon(Coordinate[] coordinates) {
        Coordinate start = coordinates[0];
        Coordinate end = coordinates[coordinates.length - 1];
        if (!start.equals2D(end)) {
            Coordinate[] result = Arrays.copyOf(coordinates, coordinates.length + 1);
            result[result.length - 1] = end;
            return result;
        } else if (coordinates.length == 3) {
            throw new IllegalArgumentException("This is not a valid polygon");
        } else {
            return coordinates;
        }
    }

    /**
     *
     * @param coordinates
     * @return
     */
    public static boolean isConvex(Coordinate[] coordinates) {
        if (coordinates == null || coordinates.length == 0) {
            throw new IllegalArgumentException("coordinates must not be null or empty");
        }
        Geometry polygon = createGeometry(coordinates);
        return polygon.equalsTopo(polygon.convexHull());
    }

    /**
     *
     * @param coordinates
     * @return
     */
    public static boolean isConcav(Coordinate[] coordinates) {
        return !isConvex(coordinates);
    }

    /**
     *
     * @param polygon1
     * @param polygon2
     * @return
     */
    public static Geometry intersection(Coordinate[] polygon1, Coordinate[] polygon2) {
        if (polygon1 == null || polygon2 == null) {
            throw new IllegalArgumentException("polygon1 and polygon2 must not be null");
        }
        Geometry polygon1g = createGeometry(polygon1);
        Geometry polygon2g = createGeometry(polygon2);
        return polygon1g.intersection(polygon2g);
    }

    /**
     *
     * @param polygon1
     * @param polygon2
     * @return
     */
    public static Geometry union(Coordinate[] polygon1, Coordinate[] polygon2) {
        if (polygon1 == null || polygon2 == null) {
            throw new IllegalArgumentException("polygon1 and polygon2 must not be null");
        }
        Geometry polygon1g = createGeometry(polygon1);
        Geometry polygon2g = createGeometry(polygon2);
        return polygon1g.union(polygon2g);
    }

    /**
     *
     * @param polygon1
     * @param polygon2
     * @return
     */
    public static boolean colision(Coordinate[] polygon1, Coordinate[] polygon2) {
        if (polygon1 == null || polygon2 == null) {
            throw new IllegalArgumentException("polygon1 and polygon2 must not be null");
        }
        Geometry polygon1g = createGeometry(polygon1);
        Geometry polygon2g = createGeometry(polygon2);
        return polygon1g.intersects(polygon2g);
    }

    /**
     *
     * @param polygon1
     * @param coords
     * @return
     */
    public static boolean colision(Coordinate[] polygon1, Coordinate coords) {
        if (polygon1 == null || coords == null) {
            throw new IllegalArgumentException("polygon1 and point must not be null");
        }
        Geometry polygon1g = createGeometry(polygon1);
        Point point = factory.createPoint(coords);
        return !polygon1g.disjoint(point);
    }
}
