import java.util.Comparator;

class CounterClockwiseComparator implements Comparator<Point> {

    @Override
    public int compare(Point p, Point q) {
        return 0;
    }
}

public class Point {
    public final int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    private int det(Point p1, Point p2) {
        int det = p1.x * (p2.y - this.y);
        det += -p1.y * (p2.x - this.x);
        det += (p2.x * this.y) - (p2.y * this.x);
        
        return det;
    }
}
