package PATTERNS;
import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
    
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int divisor =2;
        boolean flag = true;
        
        while(divisor <= n-1) {
            if ( n % divisor == 0) {
                flag = false ;
            }
            divisor++;
        }
          if ( flag == true ) {
            System.out.println(n + " is a prime no.");
          } else {
            System.out.println(n + " is not a prime no." );
          }
      }
       
    }
    

