package ARRAYS.questions;

import java.util.Scanner;

public class lowup {
    static Scanner scn = new Scanner(System.in);

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 3, 5 };
       // System.out.println("how many items?");
        int item = scn.nextInt();
        int index = lowerBound(item, arr);
        int index2 = upperBound(item, arr);
        System.out.println("Lower Bound: " + index);
        System.out.println("Upper Bound: " + index2);
    }

    public static int lowerBound(int item, int[] arr) {
        int answer = -1;
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] < item) {
                low = mid + 1;
            } else if (arr[mid] > item) {
                high = mid - 1;
            } else if (arr[mid] == item) {
                answer = mid;
                high = mid - 1;
            }
        }
            return answer;
        

    }
    public static int upperBound(int item, int[] arr) {
        int answer = -1;
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] < item) {
                low = mid + 1;
            } else if (arr[mid] > item) {
                high = mid - 1;
            } else if (arr[mid] == item) {
                answer = mid;
                low= mid + 1;
            }
        }
        return answer;
    }
}
