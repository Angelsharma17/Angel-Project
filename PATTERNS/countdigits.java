package PATTERNS;
import java.util.Scanner;

public class countdigits {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = var.nextInt();
        System.out.println(" Enter the digit to be counted");
        int d = var.nextInt();
        int digit = n;
        int count = 0;
        while (digit > 0) {
            digit = digit % 10;
            if (digit == d) {
                count++;
            }
            digit = digit / 10;

        }
        System.out.println(count);

        var.close();

    }
}
