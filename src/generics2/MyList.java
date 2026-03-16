package generics2;

public interface MyList<T> {
    void insert(T o);
    int remove(T o);
    T get (int index);
    int size();
    void print();
}
