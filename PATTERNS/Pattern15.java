package PATTERNS;
import java.util.Scanner;

public class Pattern15 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nr = 2 * n - 1;

        int nst = n;
        int spaces = n / 2;
        int row = 1;
        while (row <= nr) {
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                System.out.print("*");
                cst++;
            }
            System.out.println();
            if (row <= n - 1) {
                spaces = spaces + 2;
                nst = nst - 1;
            } else {
                spaces = spaces - 2;
                nst = nst + 1;
            }
            row++;
        }
        var.close();
    }
} 
