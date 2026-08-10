package ARRAYS;

public class arrselectionsort {
    public static void  main (String [] args){
        int [] arr = { 88,11,44,99,55};
        arr = selectionSort(arr);
        display(arr);
    }
    public static int [] selectionSort( int [] arr){
        for( int counter =0 ; counter < arr.length-1; counter++){
            int min = counter;
            for( int i = counter +1; i < arr.length; i++){
                if ( arr[i] < arr[min]){
                    min= i;
                }
            }
            int temp = arr[min];
            arr[min] = arr[counter];
            arr[counter] = temp;
        }
        return arr;
    }

    public static void display( int [] arr) {
        for ( int i =0 ; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
