package PATTERNS;
import java.util.Scanner;

public class Pattern24 {

    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int val ;

        int nst = 1;
        int spaces = n - 1;

        int row = 1;
        while (row <= n) {
            val= row;
            
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                cst++;
            }
            int nsp2 = 1;
            while (nsp2 <= spaces) {
                System.out.print(" ");
                nsp2++;
            }
            // prep
            System.out.println();
            nst = nst + 2;
            spaces--;
            row++;

        }
        var.close();
    }
}
