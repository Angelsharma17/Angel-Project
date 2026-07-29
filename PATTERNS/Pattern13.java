package PATTERNS;
import java.util.Scanner;

public class Pattern13 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nr = 2 * n - 1;
        int nst = 1;
        // rows
        int rows = 1;
        while (rows <= nr) {
            // work
            int cst = 1;
            while (cst <= nst) {
                System.out.print("*");
                cst++;
            }
            // prep
            System.out.println();
            if (rows <= nr / 2) {
                nst++;
            } else {
                nst--;
            }
             rows++; // v imp should be outside if else
        }

    }

}
