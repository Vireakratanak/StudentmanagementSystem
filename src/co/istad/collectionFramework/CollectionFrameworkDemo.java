package co.istad.collectionFramework;

import java.util.ArrayList;
import java.util.List;

public class CollectionFrameworkDemo {
    public static void main(String[] args) {
        // Normal or static array
        // int[] numbers = new int[5];

        // Dynamic array
        // Default size = 10 => 15 => 20

        // How to create array list
        // 1. use polymorphism
        List<Integer> numbers = new ArrayList<>();

        // 2. normal
        ArrayList<Integer> normalNumbers = new ArrayList<>();
        numbers.add(100);
        numbers.add(200);
        numbers.add(300);

        // Update element of array list
        numbers.set(0, 1000);

        numbers.add(1,90);

        numbers.addFirst(80);
        numbers.addLast(99);

        numbers.remove(Integer.valueOf(300));
        numbers.removeFirst();

        for (int i = 0; i <numbers.size(); i++) {
            System.out.println("normal for: " + numbers.get(i));
        }

        //Enhance for or for-each
        for (Integer num : numbers){
            System.out.println("enhance for: " + num);

        }

    }
}
