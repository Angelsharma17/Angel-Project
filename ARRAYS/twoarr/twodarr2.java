package ARRAYS.twoarr;
import java.util.Scanner;

public class twodarr2 {
    // how to take input from user to create a 2d array
    public static void main(String[] args){
        int [][] arr = takeInput();
        // or u can print a given set of elements in a 2d array like dis
        //int [][] arr= {{11,12,13},{12,24},{15}};
        display(arr);

    }
    private static int [][] takeInput(){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int rows = scn.nextInt();
        int [][]arr = new int [rows][];
        for(int row =0; row< rows; row++){
            System.out.println("Enter the number of coloumns for row" + row);
            int columns = scn.nextInt();
            arr[row] = new int[columns];
            for( int column =0; column< columns; column ++){
                System.out.println("Enter the element for row" + row + "and column" + column);
                  arr[row][column]= scn.nextInt();     
            }

        }
        return arr;
    }
    private static void display (int [][]arr){
        for(int row= 0; row < arr.length; row++ ){
            for(int column =0; column< arr[row].length; column++ ){
                System.out.print(arr[row][column] + " ");
            }
            System.out.println();
    
        }
    }
        
    }
    
    
    

