package STRING;
import java.util.Scanner;

public class s2 {
    // printing every substring in a string 
    public static void main(String [] args){
        Scanner scn = new Scanner (System.in);
        String str = scn.nextLine();
        for(int si=0; si<=str.length()-1; si++){
            
            for(int ei = si+1; ei<=str.length(); ei++){
                System.out.println(str.substring(si,ei));
            }
        }
        scn.close();
    }
    
}

        
    
