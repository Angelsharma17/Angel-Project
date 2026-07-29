package PATTERNS;
import java.util.Scanner;

public class Pattern21 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nst = 1;
        int spaces = 2 * n - 3;
        // rows
        int rows = 1;
        while (rows <= n) {
            // stars work
            int cst = 1;
            while (cst <= nst) {
                System.out.print("*");
                cst++;
            }
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }

            int cst2;
            if (rows == n) {
                cst2 = 2;
            } else {
                cst2 = 1;
            }
            while (cst2 <= nst) {
                System.out.print("*");
                cst2++;

            }

            // prep
            System.out.println();
            nst = nst + 1;
            spaces = spaces - 2;
            rows++;

        }
        var.close();
    }
}
