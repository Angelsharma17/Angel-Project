package ARRAYS.questions;

public class sort {
    // counting sort
    public static void main(String [] args){
        int[] arr= {1,3,2,6,5};
        for (int j=0 ; j< arr.length-1; j++){
        for (int i =0; i< arr.length-1; i++){
            if (arr[i]>arr[i+1]){
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
    }
    
        display(arr);
    }
        public static void display(int [] arr){
        // display the sorted array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
    

