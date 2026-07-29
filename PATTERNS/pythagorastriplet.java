package PATTERNS;
import java.util.Scanner;

public class pythagorastriplet {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int a = var.nextInt();

        if (a % 2 == 0) {
            int b = ((a / 2)* (a/2)) - 1;
            int c = ((a / 2)* (a/2)) + 1;
            System.out.println(b + " " + c);
        } else {
            int b = ((a * a) - 1) / 2;
            int c = ((a * a) + 1) / 2;
            System.out.println(b + " " + c);
        }
        var.close();
    }
}
