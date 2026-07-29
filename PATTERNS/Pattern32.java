package PATTERNS;
import java.util.Scanner;

public class Pattern32 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nr = 2 * n - 1;
        int nst = 1;
        int row = 1;
        while (row <= nr) {
            int val = row;
            if ( row<= nr/2){
                val = row;
            }else{
                val= nr-row +1;
            }
            int cst = 1;
            while (cst <= nst) {
                if (cst % 2 == 0) {
                    System.out.print("* ");
                    cst++;
                } else {
                    System.out.print(val);
                    
                    cst++;
                }
            }
            System.out.println();
            if (row <= n - 1) {
                nst += 2;
            } else {
                nst -= 2;
            }
            row++;

        }
        var.close();
    }
}
