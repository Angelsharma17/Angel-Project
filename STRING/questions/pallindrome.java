package STRING.questions;
import java.util.Scanner;
public class pallindrome {
    public static void main(String[] args) {
        System.out.println("enter a string");
        Scanner scn = new Scanner (System.in);
        String str = scn.nextLine();
       // String str = "abba";
        boolean found = true;
        int left = 0;
        int right= str.length()-1;
        while(left < right){
            if( str.charAt(left)== str.charAt(right)){
                found = true;
               } else { 
                found = false;
                break;
            }
            left ++;
            right--;
        }
         System.out.println(found);
         scn.close();
    }
    
}