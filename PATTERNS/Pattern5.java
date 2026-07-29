package PATTERNS;
import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int spaces = 0;
        int nst = n;

        int row = 1;
        while (row <= n) {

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
            row++;
            nst = nst - 1;
            spaces = spaces + 1;

        }

    }

}
