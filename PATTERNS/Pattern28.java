package PATTERNS;
import java.util.Scanner;

public class Pattern28 {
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
                System.out.print(val + "\t");
                if (cst <= nst / 2) {
                    val++;
                } else {
                    val--;
                }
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
