/******************************************************************************
 *
 * MAC0121 ALGORITMOS E ESTRUTURAS DE DADOS I
 * Aluno: Mateus Cruzatto Ramos
 * Numero USP: 17829638
 * Tarefa: EP02
 * Data: 11/10/2026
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

public class Pentomino {
    private final static int[][] F = { { 1, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 0, 2 } };
    private final static int[][] I = { { 0, 0 }, { 1, 0 }, { 2, 0 }, { 3, 0 }, { 4, 0 } };
    private final static int[][] L = { { 0, 0 }, { 1, 0 }, { 2, 0 }, { 3, 0 }, { 3, 1 } };
    private final static int[][] N = { { 2, 0 }, { 3, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 } };
    private final static int[][] P = { { 0, 0 }, { 1, 0 }, { 2, 0 }, { 0, 1 }, { 1, 1 } };
    private final static int[][] T = { { 0, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 0, 2 } };
    private final static int[][] U = { { 0, 0 }, { 1, 0 }, { 1, 1 }, { 0, 2 }, { 1, 2 } };
    private final static int[][] V = { { 0, 0 }, { 1, 0 }, { 2, 0 }, { 2, 1 }, { 2, 2 } };
    private final static int[][] W = { { 0, 0 }, { 1, 0 }, { 1, 1 }, { 2, 1 }, { 2, 2 } };
    private final static int[][] X = { { 1, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 1, 2 } };
    private final static int[][] Y = { { 1, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 3, 1 } };
    private final static int[][] Z = { { 0, 0 }, { 0, 1 }, { 1, 1 }, { 2, 1 }, { 2, 2 } };

    private static final char[] NAMES = { 'F', 'I', 'L', 'N', 'P', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };
    private static final int[][][] PIECES = { F, I, L, N, P, T, U, V, W, X, Y, Z };

    private static int[][] rotatedByQuarterTurns(int[][] piece, int quarterTurns) {
        int[][] rotated = new int[piece.length][2];

        for (int i = 0; i < piece.length; i++) {
            int x = piece[i][0];
            int y = piece[i][1];

            switch (quarterTurns) {
                case 1:
                    rotated[i][0] = -y;
                    rotated[i][1] = x;
                    break;
                case 2:
                    rotated[i][0] = -x;
                    rotated[i][1] = -y;
                    break;
                case 3:
                    rotated[i][0] = y;
                    rotated[i][1] = -x;
                    break;
                default:
                    rotated[i][0] = x;
                    rotated[i][1] = y;
                    break;
            }
        }

        return rotated;
    }

    private static int[][] rotated90(int[][] piece) {
        return rotatedByQuarterTurns(piece, 1);
    }

    private static int[][] rotated180(int[][] piece) {
        return rotatedByQuarterTurns(piece, 2);
    }

    private static int[][] rotated270(int[][] piece) {
        return rotatedByQuarterTurns(piece, 3);
    }

    private static int[][] reflected(int[][] piece) {
        int[][] reflected = new int[piece.length][2];

        for (int i = 0; i < piece.length; i++) {
            int x = piece[i][0];
            int y = piece[i][1];

            reflected[i][0] = -x;
            reflected[i][1] = y;
        }

        return reflected;
    }

    private static void normalize(int[][] piece) {
        int minX = piece[0][0];
        int minY = piece[0][1];

        for (int i = 1; i < piece.length; i++) {
            int x = piece[i][0];
            int y = piece[i][1];

            minX = x < minX ? x : minX;
            minY = y < minY ? y : minY;
        }

        for (int i = 0; i < piece.length; i++) {
            piece[i][0] -= minX;
            piece[i][1] -= minY;
        }
    }

    private static int[][][] orientations(int[][] piece) {
        int[][] reflected = reflected(piece);

        final int[][][] orientations = {
                piece,
                rotated90(piece),
                rotated180(piece),
                rotated270(piece),
                reflected,
                rotated90(reflected),
                rotated180(reflected),
                rotated270(reflected)
        };

        for (int i = 0; i < orientations.length; i++) {
            normalize(orientations[i]);
        }

        return orientations;
    }

    public static boolean solve(char[][] board) {
        return false;
    }

    public static void main(String[] args) {
        StdOut.println(orientations(F).length);
    }
}
