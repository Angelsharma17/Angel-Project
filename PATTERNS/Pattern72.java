package PATTERNS;
import java.util.Scanner;

public class Pattern72 {
   public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int row = 1;
        while (row <= n) {
            if (row == 1 || row == n) {
                // First and last row: print n stars
                int cst = 1;
                while (cst <= n) {
                    System.out.print("*");
                    cst++;
                }
            } else {
                // Middle rows: print star, spaces, star
                System.out.print("*");

                int spaces = n - 2;
                int nsp = 1;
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
