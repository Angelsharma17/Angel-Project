package PATTERNS;
import java.util.Scanner;

public class Pattern7 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nst = n;
        int spaces = 0;

        int row = 1;
        while (row <= n) {
            if ( row == 1 || row ==n) {
                int cst = 1;
                while (cst <= nst) {
                    System.out.print("*");
                    cst++;
                  } 
                 } else {
                    System.out.print("*");
                    spaces = n-2;
                    int nsp =1;
                    while (nsp <= spaces) {
                        System.out.print(" ");
                        nsp++;
                    }
                System.out.print("*");
            }
           
            System.out.println();
            
            row++;

        }
        var.close();
    }
}
