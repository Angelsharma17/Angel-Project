package PATTERNS;
import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int rows = 1;
        while (rows <= n) {
            int coloumns = 1;
            while (coloumns <= n) {
                System.out.print("*");
                coloumns++;
            }
            System.out.println();
            rows++;
        }
    }
}
