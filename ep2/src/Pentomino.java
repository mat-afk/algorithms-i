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
    private static final int[][][][] ORIENTATIONS = orientations(PIECES);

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

    private static int[][] copyPiece(int[][] piece) {
        int[][] copy = new int[piece.length][2];

        for (int i = 0; i < piece.length; i++) {
            copy[i][0] = piece[i][0];
            copy[i][1] = piece[i][1];
        }

        return copy;
    }

    private static int[][][] orientations(int[][] piece) {
        int[][] original = copyPiece(piece);
        int[][] reflected = reflected(original);

        int[][][] orientations = {
                original,
                rotated90(original),
                rotated180(original),
                rotated270(original),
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

    private static int[][][][] orientations(int[][][] pieces) {
        int n = pieces.length;
        int[][][][] orientations = new int[n][][][];

        for (int i = 0; i < n; i++) {
            orientations[i] = orientations(pieces[i]);
        }

        return orientations;
    }

    private static boolean canPlace(char[][] board, int[][] piece, int startRow, int startCol) {
        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < piece.length; i++) {
            int[] cell = piece[i];

            int row = startRow + cell[1];
            int col = startCol + cell[0];

            // a célula precisa estar dentro do tabuleiro
            if (row < 0 || row >= rows || col < 0 || col >= cols) {
                return false;
            }

            // só podemos ocupar células livres
            if (board[row][col] != '\0') {
                return false;
            }
        }

        return true;
    }

    private static void place(char[][] board, int[][] piece, int startRow, int startCol, char name) {
        for (int i = 0; i < piece.length; i++) {
            int[] cell = piece[i];

            int row = startRow + cell[1];
            int col = startCol + cell[0];

            board[row][col] = name;
        }
    }

    private static void remove(char[][] board, int[][] piece, int startRow, int startCol) {
        for (int i = 0; i < piece.length; i++) {
            int[] cell = piece[i];

            int row = startRow + cell[1];
            int col = startCol + cell[0];

            board[row][col] = '\0';
        }
    }

    private static int[] findFreeCell(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == '\0') {
                    return new int[] { row, col };
                }
            }
        }

        return new int[] { -1, -1 };
    }

    private static boolean backtrack(char[][] board, boolean[] used) {
        int[] freeCell = findFreeCell(board);

        int freeRow = freeCell[0];
        int freeCol = freeCell[1];

        // nenhuma célula livre foi encontrada
        if (freeRow == -1 || freeCol == -1) {
            return true;
        }

        for (int i = 0; i < PIECES.length; i++) {
            if (used[i]) {
                continue;
            }

            for (int j = 0; j < ORIENTATIONS[i].length; j++) {
                int[][] orientation = ORIENTATIONS[i][j];

                for (int k = 0; k < orientation.length; k++) {
                    int[] cell = orientation[k];

                    int startRow = freeRow - cell[1];
                    int startCol = freeCol - cell[0];

                    if (!canPlace(board, orientation, startRow, startCol)) {
                        continue;
                    }

                    place(board, orientation, startRow, startCol, NAMES[i]);
                    used[i] = true;

                    if (backtrack(board, used)) {
                        return true;
                    }

                    // a tentativa não levou a uma solução, então devemos desfazer as alterações
                    remove(board, orientation, startRow, startCol);
                    used[i] = false;
                }
            }
        }

        return false;
    }

    private static char[][] transpose(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        char[][] transposed = new char[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = board[i][j];
            }
        }

        return transposed;
    }

    public static boolean solve(char[][] board) {
        if (board == null) {
            return false;
        }

        if (board.length == 0) {
            return true;
        }

        if (board[0] == null) {
            return false;
        }

        int rows = board.length;
        int cols = board[0].length;

        // o tabuleiro deve ser retângular
        for (int i = 0; i < board.length; i++) {
            char[] row = board[i];

            if (row == null || row.length != cols) {
                return false;
            }
        }

        // se houver mais colunas que linhas, transpomos board para melhorar a
        // eficiência
        boolean shouldTranspose = cols > rows;

        char[][] workingBoard = shouldTranspose ? transpose(board) : board;

        boolean solved = backtrack(workingBoard, new boolean[PIECES.length]);

        // copia a solução de volta para a orientação original
        if (solved && shouldTranspose) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    board[i][j] = workingBoard[j][i];
                }
            }
        }

        return solved;
    }

    public static void main(String[] args) {
        int rows = StdIn.readInt();
        int cols = StdIn.readInt();
        int blocked = StdIn.readInt();

        char[][] board = new char[rows][cols];

        for (int i = 0; i < blocked; i++) {
            int blocedRow = StdIn.readInt();
            int blockedCol = StdIn.readInt();

            board[blocedRow][blockedCol] = 'B';
        }

        solve(board);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                StdOut.print(board[i][j]);
            }
            StdOut.println();
        }
    }
}
