package ARRAYS.questions;

public class sortinginlt {
    public static void main (String [] args){
    int [] arr = {0,1,2,1,2};
    int n = arr.length ;
    System.out.println(n);
    int low = 0;
    int mid = 0;
    int high = arr.length -1 ;
    while( mid<=high){
        if(arr[mid] == 0){
            swap(arr,low,mid);
            low++;
            mid++;
        }
        else if( arr[mid] == 1 ){
            mid++;
        }
        else { swap(arr,mid,high);
            high--;
        }
        display(arr);
    }
    }

    public static void swap(int [] arr, int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void display(int [] arr){
        for( int i =0; i<= arr.length -1; i++){
            System.out.print(arr[i] + " ");
        }
        System.err.println();
    }


}
