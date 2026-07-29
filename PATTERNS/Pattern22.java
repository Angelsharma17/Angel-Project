package PATTERNS;
import java.util.Scanner;

public class Pattern22 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nst = 2 * n - 1;
        int nst2= n;
        int spaces = -1;

        int row = 1;
        while (row <= n) {
            if (row == 1) {
                int cst = 1;
                while (cst <= nst ) {
                    System.out.print("*");
                    cst++;
                }
            } else {
            
            int cst = 1;
            while (cst <= nst2) {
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
        }
    
            System.out.println();
            spaces = spaces + 2;
            nst2 = nst2 - 1;
            row++;

        }
        var.close();
    }
}
