package PATTERNS;
import java.util.Scanner;

public class fibonaccipattern {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nr = n * (n + 1) / 2;
        int nst = 1;
        int count = 0;

        int a = 0;
        int b = 1;

        int i = 1;
        while (i <= n) {
            int cst = 1;
            while (cst <= nst  && count <= nr) {

                System.out.print(a + " ");

                int sum = a + b;
                a = b;
                b = sum;
                cst++;
                count++;
            }

            System.out.println();
            nst++;
            i++;
        }
        var.close();
    }
}
