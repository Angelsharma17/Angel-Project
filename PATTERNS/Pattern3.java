package PATTERNS;
import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst = n;

        int row = 1;
        while (row <= n) {
            int cst = 1;
            while (cst <= nst) {
                System.out.print("*");
                cst++;
            }
            nst = nst - 1; // Decrease the number of stars to print in each row
            row++;
            System.out.println();

        }

    }
}
