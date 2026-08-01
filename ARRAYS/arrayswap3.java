package ARRAYS;

public class arrayswap3 {
    public static void main(String[] args) {
        //int i =0;
        //int j = 2;
        // swapping values of 2 arrays
        
        int [] arr = {10,20,30,40,50};
        int [] otherArr = {100,200,300};
        System.out.println("Before Swap: " + arr [0] + "," + otherArr[0]) ;
        swap(arr, otherArr);
        System.out.println("After Swap" + arr[0] + "," + otherArr[0]);
    }
    public static void swap(int[] arr, int[] otherArr){
        int temp = arr[0] ;
        arr[0] = otherArr[0] ;
        otherArr[0] = temp ;
    }
}
       
        