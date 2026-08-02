package ARRAYS;
import java.util.Scanner;

public class arrlinearsearch {
    static Scanner scn = new Scanner(System.in);
    public static void main(String[] args) {
        
        int [] arr ={10,20,30,40,50};
        int item = scn.nextInt();
        int index = linearSearch(arr, item);
        System.out.println("Index: " + index);
    }
    public static int linearSearch(int [] arr, int item){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == item) {
                return i;
            }
        }
        return -1;
    }
    
}
