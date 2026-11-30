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
    // - Caso base: o nó é nulo e criamos um novo
    // - Se key < node.key, inserimos à esquerda. Se a nova árvore não obedecer à heap, fazemos uma rotação à direita.
    // - Senão, inserimos à direita. Se a nova árvore não obedecer à heap, fazemos uma rotação à esquerda.
    private Node insertInto(Node node, int key) {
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

    // Vamos assumir lo < hi
    public int count(int lo, int hi) {
        throw new UnsupportedOperationException("TODO");
    }
}
