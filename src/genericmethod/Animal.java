package genericmethod;

import java.lang.classfile.attribute.StackMapFrameInfo;

public class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public boolean equals(Object o){
        if(o instanceof Animal a){
            if(a.name.equalsIgnoreCase(this.name) && a.age == this.age){
                return true;
            }
        }
        return super.equals(o);
    }
}
