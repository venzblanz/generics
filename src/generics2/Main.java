package generics2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyMap<String, Integer> map1;
        MyMap<Integer, String> map2;
        MyMap<Double, Long> map3;
        Scanner sc = new Scanner(System.in);
        System.out.print("Select test case: ");
        int tc = sc.nextInt();
        switch (tc) {
            case 1:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 6);
                map1.put("Serato", 10);
                map1.print();
                break;
            case 2:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 6);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                System.out.println(map1.put("And", 6));
                map1.put("Normal", 8);
                map1.print();
            case 3:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 6);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                System.out.println(map1.put("Jay", 1));
                map1.put("Normal", 8);
                map1.print();
                break;
            case 4:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 6);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                map1.print();
                System.out.println(map1.delete("Cool"));
                map1.print();
                break;
            case 5:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 7);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                map1.print();
                System.out.println(map1.delete("Cool"));
                map1.print();
                break;
            case 6:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 7);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                map1.print();
                System.out.println(map1.delete("Jay"));
                map1.print();
                break;
            case 7:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 7);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                System.out.println(map1.delete("Jay"));
                map1.print();
                System.out.println("Length: " + map1.len());
                break;
            case 8:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 7);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                map1.print();
                System.out.println("Get Vince: " + map1.get("Vince"));
                System.out.println("Get Jay: " + map1.get("Jay"));
                break;
            case 9:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 7);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                map1.print();
                System.out.println("Get Jay: " + map1.get("Jay"));
                System.out.println(map1.put("Jay", 13));
                System.out.println("Get Jay: " + map1.get("Jay"));
                map1.print();
                break;
            case 10:
                map1 = new MyMap<>();
                map1.put("Vince", 5);
                map1.put("Jay", 7);
                map1.put("Serato", 10);
                map1.put("Cool", 7);
                map1.put("Normal", 8);
                map1.print();
                System.out.println("Get Jay: " + map1.get("Jay"));
                System.out.println(map1.delete("Jay"));
                System.out.println("Get Jay: " + map1.get("Jay"));
                map1.print();
                break;
            case 11:
                map2 = new MyMap<>();
                map2.put(5, "Vince");
                map2.put(6, "Jay");
                map2.put(10, "Serato");
                map2.print();
                break;
            case 12:
                map2 = new MyMap<>();
                map2.put(5, "Vince");
                map2.put(6, "Jay");
                map2.put(10, "Serato");
                map2.put(7, "Cool");
                map2.put(1, "And");
                System.out.println(map2.put(8, "Normal"));
                map2.print();
            case 13:
                map2 = new MyMap<>();
                map2.put(5, "Vince");
                map2.put(6, "Jay");
                map2.put(10, "Serato");
                map2.put(7, "Cool");
                System.out.println(map2.put(6, "Nice"));
                map2.put(8, "Normal");
                map2.print();
                break;
            case 14:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(6,"Cool");
                map2.put(10,"Serato");
                map2.put(7,"Cool");
                map2.put(8,"Normal");
                map2.print();
                System.out.println(map2.delete(7));
                map2.print();
                break;
            case 15:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(6,"Cool");
                map2.put(10,"Serato");
                map2.put(7,"Cool");
                map2.put(8,"Normal");
                map2.print();
                System.out.println(map2.delete(6));
                map2.print();
                break;
            case 16:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(7,"Jay");
                map2.put(10,"Serato");
                map2.put(7,"Cool");
                map2.put(8,"Normal");
                map2.print();
                System.out.println(map2.delete(7));
                map2.print();
                break;
            case 17:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(7,"Jay");
                map2.put(10,"Serato");
                map2.put(7,"Cool");
                map2.put(8,"Normal");
                map2.delete(7);
                map2.print();
                System.out.println("Length: " + map2.len());
                break;
            case 18:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(7,"Jay");
                map2.put(10,"Serato");
                map2.put(1,"Cool");
                map2.put(8,"Normal");
                map2.print();
                System.out.println("Get 1: " + map2.get(1));
                System.out.println("Get 5: " + map2.get(5));
                break;
            case 19:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(7,"Jay");
                map2.put(10,"Serato");
                map2.put(7,"Cool");
                map2.put(8,"Normal");
                map2.print();
                System.out.println("Get 7: " + map2.get(7));
                System.out.println(map2.put(7, "CIT"));
                System.out.println("Get 7: " + map2.get(7));
                map2.print();
                break;
            case 20:
                map2 = new MyMap<>();
                map2.put(5,"Vince");
                map2.put(7,"Jay");
                map2.put(10,"Serato");
                map2.put(1,"Cool");
                map2.put(8,"Normal");
                map2.print();
                System.out.println("Get 7: " + map2.get(7));
                System.out.println(map2.delete(7));
                System.out.println("Get 7: " + map2.get(7));
                map2.print();
                break;
        }
    }
}
