package PATTERNS;
import java.util.Scanner;

public class Pattern27 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int spaces = n - 1;
        int nst = 1;
        int row = 1;
        while (row <= n) {
            int nsp = 1;
            while (nsp <= spaces) {
                System.out.print(" ");
                nsp++;
            }
            int val = 1;
            int cst = 1;
            
            while (cst <= nst) {
                System.out.print(val);
                if (cst <= nst / 2) {
                val++;
            } else {
                val--;
            }
                cst++;
            }
            System.out.println();
            nst = nst + 2;
            spaces--;
            row ++;
        }
        var.close();
    }
}
