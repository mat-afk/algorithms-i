/******************************************************************************
 *
 * MAC0121 ALGORITMOS E ESTRUTURAS DE DADOS I
 * Aluno: Mateus Cruzatto Ramos
 * Numero USP: 17829638
 * Tarefa: EP00
 * Data: 04/09/2026
 *
 * DECLARO QUE SOU O ÚNICO AUTOR E RESPONSÁVEL POR ESTE PROGRAMA.  TODAS AS
 * PARTES DO PROGRAMA, EXCETO AS QUE SÃO BASEADAS EM MATERIAL FORNECIDO
 * PELO PROFESSOR OU COPIADAS DO LIVRO OU DAS BIBLIOTECAS DE SEDGEWICK & WAYNE,
 * FORAM DESENVOLVIDAS POR MIM.  EM PARTICULAR, NÃO ESTOU ENTREGANDO CÓDIGO OU
 * PARTES DE CÓDIGO GERADO POR IA.
 *
 * DECLARO TAMBÉM QUE SOU RESPONSÁVEL POR TODAS AS CÓPIAS DESTE PROGRAMA E
 * QUE NÃO DISTRIBUÍ NEM FACILITEI A DISTRIBUIÇÃO DE CÓPIAS DESTE PROGRAMA.
 *
 ******************************************************************************/

public class MDC {

    public static Bezout mdcIter(long a, long b) {
        long c = a;
        long d = b;
        long previousC = 0;

        while (d != 0) {
            previousC = c;
            c = d;
            d = previousC % d;
        }

        return new Bezout(c);
    }

    public static Bezout mdcRec(long a, long b) {
        if (b == 0) {
            return new Bezout(a);
        }

        return mdcRec(b, a % b);
    }

    public static void main(String[] args) {
        while (!StdIn.isEmpty()) {
            long a = StdIn.readLong();
            long b = StdIn.readLong();

            StdOut.println(mdcRec(a, b).d);
        }
    }
}
