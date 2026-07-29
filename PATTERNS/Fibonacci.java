package PATTERNS;
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner var = new Scanner (System.in);
        int n = var.nextInt();
        int a = 0 ;
        int b = 1 ;
        
        int i =1;
        while( i <=n+1) {
            System.out.println(a);
            int sum = a + b ;
            a = b;
            b = sum ;
           
            i = i + 1;
            }
             
        
    }
    
}
