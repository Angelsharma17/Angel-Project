package PATTERNS;
import java.util.Scanner;

public class Pattern17 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nst = n / 2;
        int spaces = 1;
        // rows
        int rows = 1;
        while (rows <= n) {
            // stars work
            int cst = 1;
            while (cst <= nst) {
                System.out.print("*");
                cst++;
            }
            // spaces work
            int csp = 1;
            while (csp <= spaces) {
                System.out.print(" ");
                csp++;
            }
            int cst2 = 1;
            while (cst2 <= nst) {
                System.out.print("*");
                cst2++;
            }
            // prep
            System.out.println();
            if (rows <= n / 2) {
                 nst = nst - 1;
                spaces = spaces + 2;
            } else {
             nst = nst + 1;
             spaces = spaces - 2;
                
            }
            rows++;
        }
        var.close();
    }
}
