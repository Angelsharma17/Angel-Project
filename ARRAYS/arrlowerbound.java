package ARRAYS;

import java.util.Scanner;

public class arrlowerbound {
    static Scanner scn = new Scanner(System.in);

    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 2, 3, 3, 4, 4, 4, 5, 6 };
        int item = scn.nextInt();
        int index = lowerBound(arr, item);
        System.out.println(index);
    }

    public static int lowerBound(int[] arr, int item) {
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
}
