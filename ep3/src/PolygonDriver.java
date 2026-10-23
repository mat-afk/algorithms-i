public class PolygonDriver {
  public static void main(String[] args) {
    int n = StdIn.readInt();
    Point[] vertices = new Point[n];
    for (int i = 0; i < n; i++)
      vertices[i] = new Point(StdIn.readInt(), StdIn.readInt());

    Polygon polygon = new Polygon(vertices);

    StdOut.println(n);
    for (Point vertex : polygon.vertices())
      StdOut.println(vertex);

    int q = StdIn.readInt();
    StdOut.println(q);
    for (int i = 0; i < q; i++) {
      Point p = new Point(StdIn.readInt(), StdIn.readInt());
      StdOut.println(p + " " + (polygon.contains(p) ? 1 : 2));
      // StdOut.println(p + " " + 0);
    }
  }
}
