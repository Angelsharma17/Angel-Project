package PATTERNS;
import java.util.Scanner;

public class Pattern6 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int spaces = n/2 ;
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
            int nsp2 = 1;
            while (nsp2 <= spaces) {
                System.out.print(" ");
                nsp2++;
            }
            System.out.println();
            spaces = spaces + 2;
            nst = nst - 1;
            row++;
        }
        var.close();
    }
}