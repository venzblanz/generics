package generics;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        MyList<Animal> list = new MyArrayList<>();
        char op = '\0';
        Animal n;
        int i;
        Scanner sc = new Scanner(System.in);
        do {
            try {
                System.out.print("Op: ");
                op = sc.next().charAt(0);
                switch (op) {
                    case 'x':
                        System.out.println("Exiting...");
                        break;
                    case 'a':
                        n = new Animal(sc.next(), sc.nextInt());
                        list.insert(n);
                        break;
                    case 'g':
                        i = sc.nextInt();
                        System.out.println("Index " + i + " = " + list.get(i));
                        break;
                    case 'r':
                        n = new Animal(sc.next(), sc.nextInt());
                        System.out.println("Removed " + n + " at index " + list.remove(n));
                        break;
                    case 's':
                        System.out.println("Size = " + list.size());
                        break;
                    case 'p':
                        list.print();
                        break;
                }
            } catch (InvalidIndexException e) {
                System.out.println(e.getMessage());
            }
        } while (op != 'x');
    }
}