package PATTERNS;
import java.util.Scanner;

public class tripattern {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int spaces = n - 1;
        int nst = 1;
        int spaces2 = n - 1;

        int row = 1;
        while (row <= n) {
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int val = row;
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                if (cst <= nst / 2 ) {
                    val++;
                } else {
                    val--;
                }
                 cst++;
            }
            int nsp2 = 1;
            while (nsp2 <= spaces2) {
                System.out.print(" ");
                nsp2++;
            }
            System.out.println();
            spaces--;
            nst = nst + 2;
            spaces2--;
            row++;
        }
        var.close();
    }

}
