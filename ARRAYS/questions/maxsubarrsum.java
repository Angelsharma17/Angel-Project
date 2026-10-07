package ARRAYS.questions;

public class maxsubarrsum {
    public static void main(String[] args) {
        int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };
        int currentSum = 0;
        int maxSum = arr[0];

        for (int j = 0; j < arr.length; j++) {

            currentSum = currentSum + arr[j];

            if (currentSum < 0) {
                currentSum = 0;

            } if (maxSum <= currentSum) {
                maxSum = currentSum;
            }
        }

            System.out.println(maxSum);
        
    }
}
