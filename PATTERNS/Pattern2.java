package PATTERNS;
import java.util.Scanner;

public class Pattern2 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int rows = 1;
        while (rows <= n) {
            // work star print
            // for each row, we print stars equal to the row number
            // e.g., for row 1, print 1 star; for row 2, print 2 stars, etc.
            // this is the column count for stars in each row
            // we can use a counter to track how many stars to print

            int cst = 1;
            while (cst <= rows) {
                 System.out.print("*");
                  cst++;
            }
            // prep
            rows++;
            System.out.println();

        }

    }
}
