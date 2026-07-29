package PATTERNS;
import java.util.Scanner;

public class Dtpart11 {
    public static void main(String[] args) {
        Scanner var =new Scanner(System.in);
        char ch= var.next().charAt(0);
        System.out.println(ch);

        if (ch>=97 && ch<=122){
            System.out.println("lower case");
        }else if ( ch>=65 && ch<=90){
            System.out.println(" upper case");
        }else {
            System.out.println("invalid character");
        }
    }

    
}
