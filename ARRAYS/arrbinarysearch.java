package ARRAYS;
import java.util.Scanner;

public class arrbinarysearch {
    static Scanner scn = new Scanner(System.in);
    public static void main(String[] args){
        int [] arr = { 5, 10, 15, 20, 25, 30, 35, 40, 45, 50 };
        int item = scn.nextInt();
        int lo = 0;
        int hi = arr.length ;
        int index = binarySearch(arr, item, lo, hi);
        System.out.println("Index: " + index);

    }
    public static int binarySearch(int [] arr, int item, int lo , int hi){
        while ( lo<= hi){
            int mid = (lo+ hi)/2 ;
            if ( arr[mid] < item){
                lo = mid+ 1;
            } else if ( arr[mid]> item){
                hi = mid -1;
            } else {
                return mid;
            }
        }
        return -1;

}
}