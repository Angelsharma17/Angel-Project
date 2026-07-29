package PATTERNS;
import java.util.Scanner;

public class Pattern4 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst = 1;
        int spaces = n - 1;

        int row = 1;
        while (row <= n) {

            int csp = 1;
            while (csp <= spaces) {
                System.out.print(" ");
                csp++;
            }

            int cst = 1;
            while (cst <= nst) {
                System.out.print("*");
                cst++;
            }
            row++;
            System.out.println();
            nst = nst + 1; // Increase the number of stars to print in each row
            spaces = spaces - 1; // Decrease the number of leading spaces for the next row

        }

    }
}
