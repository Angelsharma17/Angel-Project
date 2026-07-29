package PATTERNS;
import java.util.Scanner;

public class calc {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        char ch = var.next().charAt(0);

        if (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%') {
            int N1 = var.nextInt();
            int N2 = var.nextInt();
            if (ch == '+') {
                System.out.println(N1 + "" + (char) ch + N2 + "=" + (N1 + N2));
            } else if (ch == '-') {
                System.out.println(N1 + "" + (char) ch + N2 + "=" + (N1 - N2));
            } else if (ch == '*') {
                System.out.println(N1 + "" + (char) ch + N2 + "=" + N1 * N2);
            } else if (ch == '/') {
                System.out.println(N1 + "" + (char) ch + N2 + "=" + N1 / N2);
            } else if (ch == '%') {
                System.out.println(N1 + "" + (char) ch + N2 + "=" + (N1 % N2));
            }
        } else {
            System.out.println("Invalid operation try again");
        }
        var.close();
    }
}