package ARRAYS;
import java.util.Scanner;
public class arraymax {
    static Scanner scn = new Scanner(System.in);
    public static void main(String[] args){
        int[] arr = takeInput();
        display(arr);
        int max = maxInArray(arr);
        System.out.println(max);
    }
    public static int[] takeInput() {
        System.out.println("Size of array");
        int n = scn.nextInt();

        int arr [] = new int[n];

        for ( int i=0;i <= arr.length -1; i++){
            System.out.println("Enter value for " + i + "index") ;
            arr[i] = scn.nextInt();
        }
        return arr;
    }
    public static void display ( int [] arr){
        for ( int i=0; i <= arr.length-1; i++){
            System.out.println(arr[i]);
        }
    }
    public static int maxInArray(int [] arr){
    int max = Integer.MIN_VALUE ;
    for( int i=0 ; i<= arr.length-1; i++){
        if ( arr[i] > max){
            max = arr[i];
        }
        
    }
    return max; 
    
}
}
