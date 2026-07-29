package PATTERNS;
import java.util.Scanner;

public class Pattern29 {
   public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int spaces = n - 1;
        int nst = 1;

        int row = 1;
        while (row <= n) {
            int val = row;
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print("\t");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                
                if (cst==1 || cst == nst) {
                    val = row;
                } else {
                    val =0;
                }
                System.out.print(val + "\t");
                cst++;
            }
            System.out.println();
            nst += 2;
            spaces--;
            row++;
        }
        var.close();
    }
}
 

