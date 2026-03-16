package generics;

public class MyArrayList <T>implements MyList<T>{
    private T[] array;
    private int size, capacity;

    public MyArrayList(){
        capacity = 5;
        array = (T[]) new Object[capacity];
        size = 0;
    }

    public void insert(T o){
        if(size == capacity){
            T[] newArray = (T[]) new Object[capacity*2];
            for(int i = 0; i < capacity; i++){
                newArray[i] = array[i];
            }
            array = newArray;
            capacity *= 2;
        }
        array[size++] = o;
    }
    public int remove(T o){
        if(size == 0){
            throw new InvalidIndexException();
        }
        for(int i = 0 ; i < size; i++){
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
    public T get(int index){
        if(size == 0){
            throw new InvalidIndexException();
        }else if(index < 0 || index >= size){
            throw new InvalidIndexException(size);
        }
        return array[index];
    }
    public int size(){
        return size;
    }
    public void print(){
        System.out.println("Size: " + size + "/" + capacity);
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

}
