package ARRAYS.questions;
import java.util.Scanner;
public class del {
    public static void main(String[] args) {
        Scanner scn = new Scanner (System.in);
        int cb =0;
        int n = scn.nextInt();
        boolean found = true;
        int divisor =2;
        while( divisor <= n-1){
            if ( n% divisor == 0){
                found = false;
            }else {
                found = true;
            }
            
        }
        if ( n %1 == 0 && n %n ==0){
            System.out.println(" is prime");
        }
        
    
}
