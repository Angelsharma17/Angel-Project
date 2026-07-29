package PATTERNS;
import java.util.Scanner;

public class Pattern19 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst = n / 2;
        int spaces = 1;

        int row = 1;
        while (row <= n) {
            if (row == 1 || row == n) {
                int cst = 1;
                while (cst <= n) {
                    System.out.print("*");
                    cst++;
                }
            } else {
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
                int cst2 = 1;
                while (cst2 <= nst) {
                    System.out.print("*");
                    cst2++;
                }
            }
            System.out.println();
            if (row != 1 && row != n) {
                if (row < n / 2 + 1) {
                    nst--;
                    spaces = spaces + 2;
                } else {
                    nst++;
                    spaces = spaces - 2;
                }

            }
            row++;
        }
        var.close();
    }
}
