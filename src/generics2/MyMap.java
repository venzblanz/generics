package generics2;

public class MyMap <K,V>{
    private MyArrayList<K> keys;
    private MyArrayList<V> values;
    public MyMap(){
        keys = new MyArrayList<>();
        values = new MyArrayList<>();
    }

    public V put(K key, V value){
        int pos = keys.find(key);
        if(pos == -1){
            keys.insert(key);
            values.insert(value);
            return value;
        }
        V old =  values.get(pos);
        values.replace(pos, value);
        return old;
    }
    public V get(K key){
        int pos = keys.find(key);
        if(pos == -1){
            return null;
        }
        return values.get(pos);
    }
    public int len(){
        return keys.size();
    }
    public V delete(K key){
        int pos = keys.find(key);
        if(pos == -1){
            return null;
        }
        V old = values.get(pos);
        keys.remove(key);
        values.removeAt(pos);
        return old;
    }
    void print(){
        System.out.println("KEYS Size: " + keys.size() + "/" + keys.getCap());
        keys.print();
        System.out.println("VALUES Size: " + values.size() + "/" + values.getCap());
        values.print();
    }
}
