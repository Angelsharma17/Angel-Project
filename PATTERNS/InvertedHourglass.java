package PATTERNS;
import java.util.Scanner;

public class InvertedHourglass {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nr = 2 * n + 1;
        int nst = 1;
        int spaces = 2 * n - 1;
        int val;

        int row = 1;
        while (row <= nr) {
            val = n;
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                val --;
                cst++;
            }
            int csp = 1;
            while (csp <= spaces) {
                System.out.print(" ");
                csp++;
            }
            
            int cst2;
            if (row == (n + 1)) {
                cst2 = 2;
                val = 1;
                while (cst2 <= nst) {
                    System.out.print(val);
                    val ++;
                    cst2++;
                }
            } else {
                cst2 = 1;
                val = n - nst  + 1;
                while (cst2 <= nst) {
                    System.out.print(val);
                    val ++;
                    cst2++;
                }
            }
            System.out.println();
            if (row <= n) {
                nst = nst + 1;

                spaces = spaces - 2;
            } else {
                nst = nst - 1;
                spaces = spaces + 2;
            }
            row++;
        }
    }

}
