package PATTERNS;
import java.util.Scanner;

public class Pattern26 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int spaces = n - 1;
        int nst = 1;
        

        int row = 1;
        while (row <= n) {
            int val =1;
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print("\t");
                nsp++;
            }
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val + "\t");
                val++;
                cst++;
            }
           
            System.out.println();
            
            spaces--;
            nst+=2;
            row++;
        }
        var.close();
    }
}