package ARRAYS;

public class arrinsertionsort {
    public static void main(String[] args) {
        int[] arr = {88, 11, 44, 99, 55};
        arr = insertionSort(arr);
        display(arr);
    }
    public static int [] insertionSort(int [] arr){
        for( int counter=1; counter<arr.length ;counter++){
            int val = arr[counter];
            int j = counter-1;
            while( j>=0 && arr[j] > val){
                arr[j+1] = arr[j];
                j--;
            }
            // if arr[j] < val, then we have found the correct position for val
            arr[j+1] =val;
        }
        return arr;
    }
    public static void display(int[]arr){
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
