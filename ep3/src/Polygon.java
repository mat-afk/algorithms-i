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
     * um ponto p está contido no polígono se existem vértices q e r tais que
     * p está à esquerda de pivot-q e p está à direita de pivot-r
     */
    public boolean contains(Point p) {
        int lo = 0, hi = vertices.length;
        boolean qFound = false;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            Point q = vertices[mid];

            long cross = p.cross(q, pivot);

            // p está à esquerda do vetor pivot-q
            if (cross > 0) {
                lo = mid + 1;
                qFound = true;
            } else {
                hi = mid;

                /* encontramos um vértice r tal que p não está à esquerda de pivot-r */
                if (qFound) {
                    return true;
                }
            }
        }

        return false;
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
