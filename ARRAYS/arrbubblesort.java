package ARRAYS;

public class arrbubblesort {
    public static void main(String[] args){
        int [] arr = { 80,30,45,20,10};
        arr =bubbleSort(arr);
        display(arr);
    
    }
    public static int [] bubbleSort( int [] arr){

        
        for (int counter =0; counter < arr.length -1  ; counter ++) {
            for (int j = 0; j < arr.length -1 - counter; j++){
                if ( arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    
                 } 
                
            }
        }
        return arr;
    }

    public static void display( int [] arr) {
        for ( int i =0 ; i <= arr.length -1; i++) {
            System.out.println(arr[i]);
        }
    }
    
    }
        
    
