package ARRAYS;

public class array {
    public static void main(String[] args) {
        

        //declare an array of integers
        int [] arr = null;
        System.out.println(arr);

        // allocating space in heap memory(creating an array in heap memory)
        arr = new int[5];
        System.out.println(arr);

        // get the value
        System.out.println(arr[0]);

        // set/update the value
        arr[0]= 10;
        arr[1]= 20;
        arr[2]= 30;
        arr[3]= 40;
        arr[4]= 50;
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);

        //  fwd print
        for(int i = 0; i <= arr.length-1; i++) {
            System.out.println(arr[i]);
        }

        //  bwd print
        for(int i = arr.length-1; i >= 0; i--) {
            System.out.println(arr[i]);
        }

        // enhanced for loop
        for( int val : arr){
            System.out.println(val);
        }
        // swap values in an array
        // swap2 
    
        int i =0;
        int j = 2;
        System.out.println("Before Swap: " + arr[i] + "," + arr[j]);
        Swap(arr, i, j);
        System.out.println("After Swap: " + arr[i] + "," + arr[j]);
    }
      
    public static void Swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        System.out.println("After Swap: " + arr[i] + "," + arr[j]);
    }
} 
      
      



