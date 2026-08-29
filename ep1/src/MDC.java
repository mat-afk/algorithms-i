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

    public static Bezout mdcClsIter(long a, long b) {
        long x = 1, y = 0;
        long x1 = 0, y1 = 1;

        while (b != 0) {
            long q = a / b;

            long temp = a;
            a = b;
            b = temp % b;

            temp = x;
            x = x1;
            x1 = temp - q * x1;

            temp = y;
            y = y1;
            y1 = temp - q * y1;
        }

        return new Bezout(a, x, y);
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
        long k = 1;

        while (b != 0) {
            boolean isAEven = (a & 1) == 0;
            boolean isBEven = (b & 1) == 0;

            if (isAEven && isBEven) {
                a = a >> 1;
                b = b >> 1;
                k++;
            } else if (!isAEven && isBEven) {
                b = b >> 1;
            } else if (!isAEven && !isBEven && a <= b) {
                b -= a;
            } else {
                long temp = a;
                a = b;
                b = temp;
            }
        }

        Bezout z = new Bezout(a);
        z.d = z.d << k;
        return z;
    }

    public static Bezout mdcBinRec(long a, long b) {
        if (b == 0) {
            return new Bezout(a);
        }

        boolean isAEven = (a & 1) == 0;
        boolean isBEven = (b & 1) == 0;

        if (isAEven && isBEven) {
            Bezout z = mdcBinRec(a >> 1, b >> 1);
            z.d = z.d << 1;
            return z;
        }

        if (!isAEven && isBEven) {
            return mdcBinRec(a, b >> 1);
        }

        if (!isAEven && !isBEven && a <= b) {
            return mdcBinRec(a, b - a);
        }

        return mdcBinRec(b, a);
    }

    public static void main(String[] args) {
        while (!StdIn.isEmpty()) {
            long a = StdIn.readLong();
            long b = StdIn.readLong();

            Bezout z = mdcClsIter(a, b);

            StdOut.printf("%d * %d + %d * %d = %d\n", z.x, a, z.y, b, z.d);
            StdOut.println(z.verify(a, b));
        }
    }
}
