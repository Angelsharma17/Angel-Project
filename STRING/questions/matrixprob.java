package STRING.questions;

import java.util.Scanner;
// piyush game problem

public class matrixprob {
    public static void main(String[] args) {

        char[][] arr = { { '.', '.', '*', '.' }, { '.', '#', '.', '.' }, { '*', '*', '.', '.' },
                { '.', '#', '*', '*' } };
        int N = arr.length;
        int M = arr[0].length;
        for (int row = 0; row < N; row++) {
            for (int column = 0; column < M; column++) {
                System.out.print(arr[row][column] + " ");
            }
            System.out.println();
        }
        int S = 20;
        int K = 5;

        for (int counter = 0; counter < N; counter++) {
            int row = counter;
            for (int column = 0; column < M; column++) {
                
                char a = '.';
                if (arr[row][column] == a) {
                   // S = S - 1;
                    S = S - 2;
                } else if (arr[row][column] == '*') {
                    //S = S - 1;
                    S = S + 5;
                } else if (arr[row][column] == '#') {
                    break;
                } 
                if (column!= M -1){ // if column is not the last column
                    S--; // cuz at the last row last column we dont want to decrease the strength
                }

            }
            if (S <= K) {
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes");
        System.out.println(S);

    }
}
