package generics2;

public class MyArrayList<T> implements MyList<T> {
    private T[]array;
    private int size,capacity;
    public MyArrayList(){
        capacity = 5;
        array = (T[]) new Object[capacity];
        size = 0;
    }
    public void insert(T o){
        if(size == capacity){
            T[] newArr = (T[]) new Object[capacity * 2];
            for(int i = 0; i < size; i++){
                newArr[i] = array[i];
            }
            array = newArr;
            capacity *= 2;
        }
        array[size++] = o;
    }
    public int remove(T o){
        if(size == 0){
            throw new InvalidIndexException();
        }
        for(int i = 0; i < size; i++){
            if(array[i].equals(o)){
                for(int j = i; j < size-1; j++){
                    array[j] = array[j+1];
                }
                size--;
                return i;
            }
        }
        return -1;
    }
    public T get (int index){
        if(size == 0){
            throw new InvalidIndexException();
        }else if(index < 0 || index > size){
            throw new InvalidIndexException(size);
        }
        return array[index];
    }
    public int size(){
        return size;
    }
    public int find(T o){
        for(int i = 0 ; i < size; i++){
            if(array[i].equals(o)){
                return i;
            }
        }
        return -1;
    }
    public void replace(int pos, T val){
        if(size == 0){
            throw new InvalidIndexException();
        }
        if(pos < 0 || pos >= size){
            throw new InvalidIndexException(size);
        }
        array[pos] = val;
    }
    public void removeAt(int pos){
        if(size == 0){
            throw new InvalidIndexException();
        }
        if(pos < 0 || pos >= size){
            throw  new InvalidIndexException(size);
        }
        for(int i = pos; i < size-1; i++){
            array[i] = array[i+1];
        }
        size--;
    }
    public int getCap(){
        return capacity;
    }
    public void print(){
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
