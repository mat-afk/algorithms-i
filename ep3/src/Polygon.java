/******************************************************************************
 *
 * MAC0121 ALGORITMOS E ESTRUTURAS DE DADOS I
 * Aluno: Mateus Cruzatto Ramos
 * Numero USP: 17829638
 * Tarefa: EP03
 * Data: 08/11/2026
 *
 * DECLARO QUE SOU O ÚNICO AUTOR E RESPONSÁVEL POR ESTE PROGRAMA. TODAS AS
 * PARTES DO PROGRAMA, EXCETO AS QUE SÃO BASEADAS EM MATERIAL FORNECIDO
 * PELO PROFESSOR OU COPIADAS DO LIVRO OU DAS BIBLIOTECAS DE SEDGEWICK & WAYNE,
 * FORAM DESENVOLVIDAS POR MIM. EM PARTICULAR, NÃO ESTOU ENTREGANDO CÓDIGO OU
 * PARTES DE CÓDIGO GERADO POR IA.
 *
 * DECLARO TAMBÉM QUE SOU RESPONSÁVEL POR TODAS AS CÓPIAS DESTE PROGRAMA E
 * QUE NÃO DISTRIBUÍ NEM FACILITEI A DISTRIBUIÇÃO DE CÓPIAS DESTE PROGRAMA.
 *
 ******************************************************************************/


import java.util.Arrays;
import java.util.Comparator;

class CounterclockwiseComparator implements Comparator<Point> {

    private final Point pivot;

    public CounterclockwiseComparator(Point pivot) {
        this.pivot = pivot;
    }

    @Override
    public int compare(Point a, Point b) {
        long cross = pivot.cross(a, b);

        if (cross > 0) return -1;
        if (cross < 0) return 1;
        return 0;
    }
}

public class Polygon {

    public final Point[] vertices;

    public Polygon(Point[] vertices) {
        int k = choosePivot(vertices);
        Point pivot = vertices[k];

        int n = vertices.length;
        Point[] otherVertices = new Point[n - 1];

        for (int i = 0, j = 0; i < n; i++) {
            if (i != k) {
                otherVertices[j++] = vertices[i];
            }
        }

        Arrays.sort(otherVertices, new CounterclockwiseComparator(pivot));

        Point[] ordered = new Point[n];
        ordered[0] = pivot;

        for (int i = 1; i < n; i++) {
            ordered[i] = otherVertices[i - 1];
        }

        this.vertices = ordered;
    }

    /*
     * um ponto p está contido no polígono se ele está em algum triângulo p_0 p_i
     * p_i+1, isto é, se ele está na mesma direção que todos os vetores p_0-p_i,
     * p_i-p_i+1 e p_i+1-p0.
     *
     * faremos busca binária nos triângulos do polígono.
     */
    public boolean contains(Point p) {
        int n = vertices.length;

        Point pivot = vertices[0];
        int lo = 1; // lembre que vertices[0] é o pivot
        int hi = n - 1;

        if (pivot.cross(vertices[lo], p) < 0) return false;

        if (pivot.cross(p, vertices[hi]) < 0) return false;

        while (hi - lo > 1) {
            int mid = lo + (hi - lo) / 2;
            Point q = vertices[mid];

            if (pivot.cross(q, p) > 0) {
                lo = mid;
            } else {
                hi = mid;
            }
        }

        return vertices[lo].cross(vertices[lo + 1], p) > 0;
    }

    public Point[] vertices() {
        return vertices;
    }

    private static int choosePivot(Point[] vertices) {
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

        return j;
    }
}
