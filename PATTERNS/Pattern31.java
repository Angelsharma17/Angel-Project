package PATTERNS;
import java.util.Scanner;

public class Pattern31 {

    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int nst = n;
        int row = 1;
        while (row <= n) {
          
                int val = n;
                int cst = 1;
                while (cst <= nst) {
                    if (cst == nst - row +1) {
                        System.out.print("*");
                    } else {
                        System.out.print(val);
                    }
                    val--;
                    cst++;
                }
            

            System.out.println();
            row++;

        }
        var.close();
    }
}
