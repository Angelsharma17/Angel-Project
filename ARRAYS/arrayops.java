package ARRAYS;

import java.util.Scanner;
// take array input from users

public class arrayops {
     static Scanner scn = new Scanner(System.in); // global scanner object
    public static void main (String[] args){
       
        int [] arr = takeInput();
        display(arr);
    }
    public static int [] takeInput() {
        System.out.println("Size of array: ");
        int n = scn.nextInt();

        int [] arr = new int [n];

        for(int i = 0; i<= arr.length -1; i++) {
            System.out.println("Enter the Value of 5" + i + " index");
            arr[i] = scn.nextInt();
        }
        return arr;
 }
    public static void display(int [] arr) { // display all the values
        for ( int i =0 ; i <= arr.length -1; i++) {
            System.out.println(arr[i]);
        }

    }
    
}
