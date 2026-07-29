package PATTERNS;
import java.util.Scanner;

public class Pattern71 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nst1 = n;
        int spaces = 0;
        int nst2;

        int row = 1;
        while (row <= n) {
            if (row == 1 || row == n) {
                nst1 = n;
                spaces = 0;
                nst2 = 0;
            } else {
                nst1 = 1;
                spaces = n - 2;
                nst2 = 1;
            }
            int cst = 1;
            while (cst <= nst1) {
                System.out.print("*");
                cst++;
            }
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int cst2 = 1;
            while (cst2 <= nst2) {
                System.out.print("*");
                cst2++;

            }
            System.out.println();
            row++;
        }
        var.close();
    }
}