package PATTERNS;
import java.util.Scanner;

public class caroddeven {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);

        System.out.println("enter the number of car no.'s");
        int n = var.nextInt();

        int i = 1;
        while (i <= n) {
            int evensum = 0;
            int oddsum = 0;
            int carnumber = var.nextInt();

            int j = carnumber;
            while (j > 0) {
                int digit = j % 10;
                if (j % 2 == 0) {
                    evensum = evensum + digit;
                    j = j / 10;

                } else {
                    oddsum = oddsum + digit;
                    j = j / 10;
                }
            }
            if (evensum % 4 == 0 && oddsum % 3 == 0) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
            i++;
        }
        var.close();
    }

}
