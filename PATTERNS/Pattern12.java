package PATTERNS;
import java.util.Scanner;

public class Pattern12 {
    
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int spaces = n - 1 ;
        int nst = 1;

        int row = 1;
        while (row <= n) {
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                if (cst %2==0 ){
                    System.out.print("!");
                } else {
                System.out.print("*" );
                }
                cst++;
            }
            int nsp2 = 1;
            while (nsp2 <= spaces) {
                System.out.print("\t");
                nsp2++;
            }
            System.out.println();
            spaces = spaces - 1;
            nst = nst + 2 ;
            row++;
        }

    }
}
    

