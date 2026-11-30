/******************************************************************************
 *
 * MAC0121 ALGORITMOS E ESTRUTURAS DE DADOS I
 * Aluno: Mateus Cruzatto Ramos
 * Numero USP: 17829638
 * Tarefa: EP04
 * Data: 06/12/2026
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

public class Treap implements RangeIntSet {

    private static class Node {

        int key;
        int priority;
        Node left, right;

        // As duas primeiras linhas deste construtor NÃO PODEM SER MUDADAS
        public Node(int key) {
            this.key = key;
            this.priority = TreapPriority.next();
        }
    }

    private Node root;

    public void insert(int key) {
        root = insertInto(root, key);
    }

    // Método recursivo auxiliar a insert:
    // - Caso base: o nó é nulo e criamos um novo;
    // - Se key < node.key, inserimos à esquerda. Se a nova árvore não obedecer à heap, fazemos uma rotação à direita;
    // - Senão, inserimos à direita. Se a nova árvore não obedecer à heap, fazemos uma rotação à esquerda.
    private static Node insertInto(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insertInto(node.left, key);

            if (node.left.priority > node.priority) {
                node = rotateRight(node);
            }
        } else {
            node.right = insertInto(node.right, key);

            if (node.right.priority > node.priority) {
                node = rotateLeft(node);
            }
        }

        return node;
    }

    private static Node rotateRight(Node y) {
        Node x = y.left;

        y.left = x.right;
        x.right = y;

        return x;
    }

    private static Node rotateLeft(Node x) {
        Node y = x.right;

        x.right = y.left;
        y.left = x;

        return y;
    }

    // Não precisa modificar, a não ser que requeira correções devido a
    // mudanças que você implemente em Node
    public void delete(int key) {
        root = delete(root, key);
    }

    private static Node delete(Node t, int key) {
        if (key < t.key) t.left = delete(t.left, key);
        else if (key > t.key) t.right = delete(t.right, key);
        else return merge(t.left, t.right);
        return t;
    }

    // toda chave em a deve ser menor que toda chave em b;
    // "em a" acima quer dizer "na árvore enraizada em a"
    // e similarmente para b
    private static Node merge(Node a, Node b) {
        if (a == null) return b;
        if (b == null) return a;
        if (a.priority > b.priority) {
            a.right = merge(a.right, b);
            return a;
        } else {
            b.left = merge(a, b.left);
            return b;
        }
    }

    // Vamos assumir lo < hi e contar os cruzamentos a partir da raiz.
    public int count(int lo, int hi) {
        return countFrom(root, lo, hi);
    }

    // Método recursivo auxiliar para count, contando os cruzamentos em [lo, hi] a partir de um dado nó.
    // Caso base: se o nó é nulo, não há cruzamentos;
    // Se o nó tem chave menor que lo, descartamos a árvore esquerda e procuramos na direita;
    // Se o nó tem chave maior que hi, descartamos a árvore direita e procuramos na esquerda;
    // Senão, o nó atual está examente no intervalo [lo, hi], então contamos este cruzamento mais aqueles à esquerda e à direita.
    private static int countFrom(Node node, int lo, int hi) {
        if (node == null) {
            return 0;
        }

        if (node.key < lo) {
            return countFrom(node.right, lo, hi);
        }

        if (node.key > hi) {
            return countFrom(node.left, lo, hi);
        }

        return 1 + countFrom(node.left, lo, hi) + countFrom(node.right, lo, hi);
    }
}
