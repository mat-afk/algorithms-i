public class Point {

    public final int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public long cross(Point a, Point b) {
        return (
            ((long) a.x - x) * ((long) b.y - y) -
            ((long) a.y - y) * ((long) b.x - x)
        );
    }

    public String toString() {
        return String.format("%d %d", x, y);
    }
}
