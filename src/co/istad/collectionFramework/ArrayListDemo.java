package co.istad.collectionFramework;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args){
        // Generic type must be any class
        // Generic type can not be primitive

        List<String> players = new ArrayList<>();
        List<Double> ratings = new ArrayList<>();

        players.add("Messi");
        players.add("Ronaldo");

        ratings.add(8.2);
        ratings.add(10.0);

        for (int i = 0; i < players.size(); i++) {
            System.out.println(players.get(i) + " has rating: " + ratings.get(i));
        }


    }
}
