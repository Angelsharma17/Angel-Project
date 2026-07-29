package PATTERNS;
import java.util.Scanner;

public class Sumofnnos {
    public static void main(String[] args) {
        
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        int sum = 0;
        int i = 1;
        while( i<=n) {
            sum = sum + i;
            i++;
         } 
     System.out.println("Sum of first " + n + " natural numbers is: " + sum);
   
     var.close();
    }

      
}
