package PATTERNS;
import java.util.Scanner;

public class pascaltri1 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst = 1;

        int row = 1;
        while (row <= n) {
            int val = 1;
            int cst = 1;
            while (cst <= nst) {
                if ( cst==1 || cst == nst) {
                    val =1;
                } else {
                    val = val * ( row -cst +1)/ (cst -1);
                }
                System.out.print(val + "\t");
                
                cst++;
            }
            System.out.println();
            nst++;
            row++;
        }

    }
}