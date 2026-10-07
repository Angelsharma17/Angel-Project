package ARRAYS.questions;

public class roatate {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 }, { 13, 14, 15, 16 } };
        transpose(arr);
        reverse(arr);
        display(arr);
    }
        // transpose the matrix
        public static void transpose(int[][] arr) {
        for (int row = 0; row < arr.length; row++) {
            for (int column = row; column < arr[row].length; column++) {
                int temp = arr[row][column];
                arr[row][column] = arr[column][row];
                arr[column][row] = temp;
            }
        }
    }

    // reverse
    public static void reverse(int[][] arr) {
        //for (int row = 0; row < arr.length; row++) {
            int low = 0;
            int high = arr.length - 1;
            while (low < high) {
                int [] temp = arr[low];
                arr[low] = arr[high];
                arr[high] = temp;
                low++;
                high--;
            }
        }
    

    public static void display(int[][] arr) {
        for (int rows = 0; rows < arr.length; rows++) {
            for (int columns = 0; columns < arr[rows].length; columns++) {
                System.out.print(arr[rows][columns] + " ");
            }
            System.out.println();
        }
    }
}