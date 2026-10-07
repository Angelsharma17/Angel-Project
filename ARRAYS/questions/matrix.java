package ARRAYS.questions;

import java.util.Scanner;
//matrix search

public class matrix {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int[][] arr = { { 3, 3 }, { 3, 30, 38 }, { 44, 52, 54 }, { 57, 60, 69 }, { 62 } };
        int item = scn.nextInt();
       // display(arr);

        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == item) {
                    found = true;
                }
            }
        }
        if (found) {
            System.out.println("1");
        } else {
            System.out.println("0");

        }
    }

    public static void display(int[][] arr) {
        for (int rows = 0; rows < arr.length; rows++) {
            for (int columns = 0; columns < arr[rows].length; columns++) {
                System.out.println(arr[rows][columns] + " ");
            }
            System.out.println();

        }
    }

}
