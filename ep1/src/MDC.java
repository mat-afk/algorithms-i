/******************************************************************************
 *
 * MAC0121 ALGORITMOS E ESTRUTURAS DE DADOS I
 * Aluno: Mateus Cruzatto Ramos
 * Numero USP: 17829638
 * Tarefa: EP01
 * Data: 13/09/2026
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

public class MDC {

    private static boolean isEven(long x) {
        return (x & 1L) == 0;
    }

    private static boolean isOdd(long x) {
        return !isEven(x);
    }

    public static Bezout mdcClsIter(long a, long b) {
        long r0 = a, x0 = 1, y0 = 0;
        long r1 = b, x1 = 0, y1 = 1;

        while (r1 != 0) {
            long q = r0 / r1;

            long temp = r0;
            r0 = r1;
            r1 = temp - (q * r1);

            temp = x0;
            x0 = x1;
            x1 = temp - (q * x1);

            temp = y0;
            y0 = y1;
            y1 = temp - (q * y1);
        }

        return new Bezout(r0, x0, y0);
    }

    public static Bezout mdcClsRec(long a, long b) {
        if (b == 0) {
            return new Bezout(a, 1, 0);
        }

        Bezout z = mdcClsRec(b, a % b);

        long x = z.y;
        long y = z.x - (a / b) * z.y;

        return new Bezout(z.d, x, y);
    }

    public static Bezout mdcBinIter(long a, long b) {
        long k = 0;

        while (isEven(a) && isEven(b) && a >= 0 && b >= 0) {
            a = a >> 1;
            b = b >> 1;
            k++;
        }

        boolean swapped = false;

        if (isEven(a) && isOdd(b)) {
            long temp = a;
            a = b;
            b = temp;

            swapped = true;
        }

        long r0 = a, x0 = 1, y0 = 0;
        long r1 = b, x1 = 0, y1 = 1;

        while (r1 != 0) {

            if (isOdd(r0) && isOdd(r1) && r0 <= r1) {
                r1 -= r0;
                x1 -= x0;
                y1 -= y0;
            } else if (isEven(r1)) {
                r1 = r1 >> 1;

                if (isEven(x1) && isEven(y1)) {
                    x1 = x1 >> 1;
                    y1 = y1 >> 1;
                } else {
                    x1 = (x1 + b) >> 1;
                    y1 = (y1 - a) >> 1;
                }
            } else {
                long temp = r0;
                r0 = r1;
                r1 = temp;

                temp = x0;
                x0 = x1;
                x1 = temp;

                temp = y0;
                y0 = y1;
                y1 = temp;
            }
        }

        Bezout z = new Bezout(r0 << k, x0, y0);

        if (swapped) {
            z = z.flip();
        }

        return z;
    }

    public static Bezout mdcBinRec(long a, long b) {
        if (b == 0) {
            return new Bezout(a, 1, 0);
        }

        if (isEven(a) && isEven(b)) {
            Bezout z = mdcBinRec(a >> 1, b >> 1);
            z.d = z.d << 1;
            return z;
        }

        if (isOdd(a) && isEven(b)) {
            b = b >> 1;
            return mdcBinRec(a, b).liftB2(a, b);
        }

        if (isOdd(a) && isOdd(b) && a <= b) {
            Bezout z = mdcBinRec(a, b - a);
            z.x -= z.y;
            return z;
        }

        return mdcBinRec(b, a).flip();
    }

    public static void main(String[] args) {
        while (!StdIn.isEmpty()) {
            long a = StdIn.readLong();
            long b = StdIn.readLong();

            Bezout z = mdcBinRec(a, b);

            StdOut.println(z.d);
        }
    }
}
