package PATTERNS;
import java.util.Scanner;

public class hourglasss {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nr = 2 * n + 1;
        int nst = 2 * n + 1;
        int spaces = -1 ;
        int val;

        int row = 1;
         while (row <= nr) {
            
            int nsp = 1;
            val = n - spaces;
            while (nsp <= spaces) {
                System.out.print("  ");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                if ( cst <= nst/2){
                    val --;
              //  }else if ( cst== nst/2 +1){
             //       val=0;
                } else ( cst >= nst/2){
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
