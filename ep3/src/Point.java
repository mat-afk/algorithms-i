public class Point {
    public final int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public long cross(Point a, Point b) {
        return (a.x - b.x) * (y - b.y) - (a.y - b.y) * (x - b.x);
    }

    public String toString() {
        return String.format("%d %d", x, y);
    }
}
