package PATTERNS;
import java.util.Scanner;

public class Hcf {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int divisor = var.nextInt();
        int divident = var.nextInt();

        int remainder =1;
        while (divisor % divident != 0) {
            remainder = divisor % divident;
            divident = divisor;
            divisor = remainder;
            remainder ++;
            

        }
        System.out.println(divisor);
        var.close();

    }

}
