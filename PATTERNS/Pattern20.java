package PATTERNS;
import java.util.Scanner;

public class Pattern20 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int spaces = n / 2;
        int spaces2 = 0;

        int row = 1;
        while (row <= n) {

            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            System.out.print("*");

            int nsp2 = 1;
            while (nsp2 <= spaces2) {
                System.out.print(" ");
                nsp2++;
            }
            if (row != 1 && row != n) {
            System.out.print("*");
            }

            System.out.println();

            if (row < n / 2 + 1) {
                spaces = spaces - 1;
                spaces2 = spaces2 + 2;

            } else {
                spaces = spaces + 1;
                spaces2 = spaces2 - 2;

            }
            row++;
        }
        var.close();
    }
}
