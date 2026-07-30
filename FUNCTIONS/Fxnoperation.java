package FUNCTIONS;

import java.util.Scanner;

public class Fxnoperation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int Sno = sc.nextInt();
        int Sb = sc.nextInt();
        int result = anybaseToDecimal(Sno, Sb);
        System.out.println(result);
        sc.close();
    }

    public static int anybaseToDecimal(int Sno, int Sb){
        int ans = 0;
        int multiplier = 1;
        while (Sno != 0){
            int rem = Sno % 10;
            ans = ans + rem * multiplier;
            multiplier = multiplier * Sb;
            Sno = Sno / 10;
        }
        return ans;
    }

}
 