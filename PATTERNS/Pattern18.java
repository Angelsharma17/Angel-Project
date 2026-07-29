package PATTERNS;
import java.util.Scanner;

public class Pattern18 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int spaces = n / 2;
        int nst = 1;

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
            int csp2 = 1;
            while (csp2 <= spaces) {
                System.out.print(" ");
                csp2++;
            }
            // prep
            System.out.println();
            if (row <= n / 2) {
                spaces = spaces - 1;
                nst = nst + 2;
            } else {
                spaces++;
                nst = nst - 2;

            }
            row++;

        }
        var.close();
    }
}
