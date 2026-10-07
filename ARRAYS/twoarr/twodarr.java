package ARRAYS.twoarr;

public class twodarr {
    public static void main (String [] args){
        int [][] arr = new int [3][];
        System.out.println(arr);
        arr[0] = new int [4];
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        arr[2] = new int [3];
        System.out.println(arr[2]);

        System.out.println(arr[0][2]);
        System.out.println(arr[1][2]);
    }
    
}
