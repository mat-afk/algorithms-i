// um conjunto de inteiros
public interface RangeIntSet {
    void insert(int key); // insere key que não está no conjunto
    void delete(int key); // remove key que está no conjunto
    int count(int lo, int hi); // conta chaves no intervalo [lo,hi]
}
