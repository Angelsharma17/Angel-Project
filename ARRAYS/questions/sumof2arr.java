package ARRAYS.questions;

import java.util.Scanner;

public class sumof2arr {
    static Scanner scn = new Scanner(System.in);

    public static void main(String[] args) {

        int n1 = scn.nextInt();
        int[] a1 = new int[n1];
        takeinput1(a1);
        int n2 = scn.nextInt();
        int[] a2 = new int[n2];
        takeinput2(a2);

        int[] sumarr = new int[n1 > n2 ? n1 : n2];
        
        int i = a1.length - 1;
        int j = a2.length - 1;
        int k = sumarr.length - 1;
        int carry = 0;
        

        while(k>=0){
            int sum = carry;
            if (i>=0){
                sum =sum+a1[i];
            }
            if (j>=0){
                sum =sum+a2[j];
            }
            sumarr[k] = sum % 10;
            carry = sum / 10;
            i--;
            j--;
            k--;
        }
        if (carry != 0) {
            System.out.print(carry + " ");
        }
    
        
        display(sumarr);
    }

    public static void display(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void takeinput1(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scn.nextInt();
        }
    }

    public static void takeinput2(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scn.nextInt();
        }
    }
}
