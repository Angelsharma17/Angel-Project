package ARRAYS.twoarr;

public class tdarr3 {
    // Accessing n changing values in a 2d array

    public static void main (String [] args) {
        int [][] arr = new int[3][3];
       display(arr);

        System.out.println(arr);
        System.out.println(arr[0][0]);
        arr[0][1] = 10;
        arr[2][0] = 20;
        display(arr);
    }
    public static void display(int [][] arr){
        for( int row=0; row< arr.length ; row++){
            for ( int column =0; column < arr[row].length; column++){
                System.out.print(arr[row][column] + " ");
            }
            System.out.println();
        }
    }
    
}
