package PATTERNS;
import java.util.Scanner;

public class pns1 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst = n;
        int nsp =-1;
        
        int row = 1;
        while (row <= n) {
            int val = 1;
            int cst = 1;
            while (cst <= nst) {
                System.out.print(val);
                val++;
                cst++;
            }
            int csp =1;
            while (csp<=nsp){
                System.out.print("*");
                csp++;
            }
            System.out.println();
            nst--;
            nsp = nsp +2;
            row++;
        }
    }
}