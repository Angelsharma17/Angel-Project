package ARRAYS.ARRAYLIST;

import java.util.ArrayList;

public class arrlist {
    public static void main(String[] args) {
        // initialize an ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // print the list
        System.out.println(list);

        // print the size of the ArrayList
        System.out.println(list.size());

        // add an element to the ArrayList
        list.add(10);
        System.out.println(list);
        System.out.println((list.size()));

        list.add(20);
        System.out.println(list);
        System.out.println((list.size()));

        list.add(30);
        System.out.println(list);
        System.out.println((list.size()));

        // get an element at a particular index
        list.get(0);
        System.out.println((list.get(0)));

        // remove an element at a particular index
        list.remove(2);
        System.out.println(list);
        System.out.println((list.size()));

    }
}
