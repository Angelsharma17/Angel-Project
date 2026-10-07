package ARRAYS.questions;
import java.util.Scanner;

public class pairsum {
    // 2 pair sum
    public static void main(String[]args){
        Scanner scn =new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n1 = scn.nextInt();
        int[] arr = new int[n1];
        System.out.println("Enter the elements of array");
        for (int i =0; i< arr.length; i++){
            arr[i] = scn.nextInt();
        }
        System.out.println("Enter the target sum");
        int item = scn.nextInt();
        sort(arr);
        for(int l= 0; l<=arr.length-1; l++){
            int h = arr.length-1;
            while(l<h){
                int sum = arr[l] +arr[h];
                if(sum==item){
                    System.out.println(arr[l] + " " + arr[h]);
                    l++;
                    h--;
                }
                else if(sum>item){
                    h--;
                }
                else{
                    l++;
                }
            }
        }           
        scn.close();
    }
    public static void sort(int[] arr){
        for (int i= 0; i< arr.length-1; i++){
             for (int j =0; j< arr.length-1; j++){
            if (arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }

        }
    }
    
}
