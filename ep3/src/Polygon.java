import java.util.Arrays;
import java.util.Comparator;

class CounterclockwiseComparator implements Comparator<Point> {
    private final Point pivot;

    public CounterclockwiseComparator(Point pivot) {
        this.pivot = pivot;
    }

    @Override
    public int compare(Point a, Point b) {
        long cross = b.cross(a, pivot);

        if (cross > 0) {
            return -1;
        }

        if (cross < 0) {
            return 1;
        }

        return 0;
    }
}

public class Polygon {
    public final Point[] vertices;
    public final Point pivot;

    public Polygon(Point[] vertices) {
        Point pivot = choosePivot(vertices);

        Arrays.sort(vertices, new CounterclockwiseComparator(pivot));

        this.vertices = vertices;
        this.pivot = pivot;
    }

    /*
     * um ponto p está contido no polígono se ele está em algum triângulo p_0 p_i
     * p_i+1, isto é, se ele está na mesma direção que todos os vetores p_0-p_i,
     * p_i-p_i+1 e p_i+1-p0.
     */
    public boolean contains(Point p) {
        for (int i = 0, j = 1; j < vertices.length; j = i++) {
            Point q = vertices[i];
            Point r = vertices[j];

            long d1 = p.cross(q, r);
            long d2 = p.cross(r, pivot);
            long d3 = p.cross(pivot, q);

            if (d1 == 0 || d2 == 0 || d3 == 0)
                return true;

            if (d1 < 0 && d2 < 0 && d3 < 0)
                return true;

            if (d1 > 0 && d2 > 0 && d3 > 0)
                return true;
        }

        return false;
    }

    public Point[] vertices() {
        return vertices;
    }

    private static Point choosePivot(Point[] vertices) {
        int j = 0;

        for (int i = 1; i < vertices.length; i++) {
            Point u = vertices[j];
            Point v = vertices[i];

            if (v.y < u.y) {
                j = i;
            } else if (v.y == u.y && v.x < u.x) {
                j = i;
            }
        }

        return vertices[j];
    }
}
