package PATTERNS;
import java.util.Scanner;

public class Elseif 
{
    public static void main(String[] args) {
        
        Scanner var = new Scanner(System.in);
        int age = var.nextInt();

        if (age<=11 ) {
            System.out.println("Child.");
        } else if ( age>=12 && age<=17) {
            System.out.println("Teen.");
        } else if (age>=18 && age<=59) {
            System.out.println("Adult.");
        } else if ( age>=60) {
            System.out.println("Senior.");
        }
    }
    
}
