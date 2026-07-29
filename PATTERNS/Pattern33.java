package PATTERNS;
import java.util.Scanner;

public class Pattern33 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        
        int nr = 2 * n - 1;
        int spaces = n - 1;
        int nst = 1;
        
        int row = 1;
        while (row <= n) {
            int val = n - row + 1;
            
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                if ( cst <nst /2 ){
                    val++;
                }else if  ( cst == nst/2){
                    val = 0;
                }else {
                    val--;
                }
                System.out.print(val);
                cst++;
            }
            int nsp2 = 1;
            while (nsp2 <= spaces) {
                System.out.print(" ");
                nsp2++;
            }
        
            System.out.println();
            spaces--;
            nst += 2;
            val--;
            row++;

        }
        var.close();
    }
}
