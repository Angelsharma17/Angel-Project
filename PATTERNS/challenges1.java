package PATTERNS;
import java.util.Scanner;

public class challenges1 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int spaces = n - 1;
        int nst = 1;

        int spaces2 = -1;

        int row = 1;
        while (row <= n) {
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int val;
            if ( row< n/2){
              val = row;
            } else {
                val = nst;
            }
            int cst = 1;
            while (cst <= nst) {
                 System.out.print(val);
                val--;
                cst++;
            }
            int nsp2 = 1;
            while (nsp2 <= spaces2) {
                System.out.print(" ");
                nsp2++;
            }
            if (nst > 1) {
                int val2=1;
                int cst2 = 1;
                while (cst2 <= nst) {
                    System.out.print(val2);
                    val2++;
                    cst2++;
                }
            }

            System.out.println();
            if (row <= n / 2 && row != n + 1 / 2) {
                spaces -= 2;
            } else {
                if (row >= n / 2 && row != n + 1 / 2) {
                    spaces = spaces + 2;
                }
            }
            if (row < n / 2 +1) {
                nst += 1;
            } else {
                nst--;
            }
            if (row <= n / 2) {
                spaces2 = spaces2 +2;
            } else if (row > n/2) {
                spaces2 = spaces2 - 2;

            }
            row++;
        }
        var.close();
    }
}
