package PATTERNS;
import java.util.Scanner;

public class Hourglass {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nr = 2 * n + 1;
        int nst=1;
        int spaces = 1;
        

        int row = 1;

        while (row <= nr) {
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int val = n - spaces;
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                if (cst <= n) {
                    val--;
                } else  {
                    val++;
                }
                
                cst++;
            }

            System.out.println();
            if (row <= n) {
                spaces = spaces + 1;

            } else {
                spaces = spaces - 1;

            }
            if (row <= n) {
                nst = nst - 2;
            } else {
                nst = nst + 2;
            }
            row++;

        }

    }
}