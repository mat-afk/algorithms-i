import java.awt.Color;

public class PolygonVisualizer {
  private static final int CANVAS_SIZE = 800;
  private static final int COORD_LIMIT = 1000000;
  private static final double EDGE_RADIUS = 0.002;
  private static final double VERTEX_RADIUS = 0.009;
  private static final double QUERY_RADIUS = 0.006;

  public static void main(String[] args) {
    final int n = StdIn.readInt();
    Point[] polygon = new Point[n];
    for (int i = 0; i < n; i++)
      polygon[i] = new Point(StdIn.readInt(), StdIn.readInt());

    StdDraw.setCanvasSize(CANVAS_SIZE, CANVAS_SIZE);
    StdDraw.setXscale(-COORD_LIMIT, COORD_LIMIT);
    StdDraw.setYscale(-COORD_LIMIT, COORD_LIMIT);
    StdDraw.enableDoubleBuffering();

    StdDraw.setPenColor(StdDraw.BLACK);
    StdDraw.setPenRadius(EDGE_RADIUS);
    for (int i = 0; i < n; i++) {
      Point a = polygon[i];
      Point b = polygon[(i + 1) % n];
      StdDraw.line(a.x, a.y, b.x, b.y);
    }

    StdDraw.setPenRadius(VERTEX_RADIUS);
    for (Point p : polygon)
      StdDraw.point(p.x, p.y);

    int q = StdIn.readInt();
    StdDraw.setPenColor(Color.RED);
    StdDraw.setPenRadius(QUERY_RADIUS);
    Color[] colors = { Color.BLACK, Color.BLUE, Color.RED };
    for (int i = 0; i < q; i++) {
      final int x = StdIn.readInt();
      final int y = StdIn.readInt();
      final int type = StdIn.readInt();
      StdDraw.setPenColor(colors[type]);
      StdDraw.point(x, y);
    }

    StdDraw.show();
  }
}
