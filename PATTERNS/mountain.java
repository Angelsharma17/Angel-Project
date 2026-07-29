package PATTERNS;
import java.util.Scanner;

public class mountain {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst = 1;
        int spaces = 2*n -3;
        int val =1;

        int row = 1;
        while (row <= n) {
            val =1;
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                val++;
                cst++;
            }
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            
            int cst2;
            if ( row ==n ) {
                cst2 =2;
                val=row -1;
            }else {
                cst2 = 1;
                val =row;
            }
            
            while (cst2 <= nst) {
                System.out.print(val);
                val--;
                cst2++;
            }

            System.out.println();
            nst = nst + 1;
            spaces = spaces - 2;
            row++;
        }
    }
}
