package RECURSION;
import java.util.Scanner; 

public class inc {
    // doin work while stack is falling
    //ascending order
    public static void main(String [] args){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        PI(n);

        scn.close();
    }
    public static void PI (int n){
        if (n==0){
            return;
        }
        PI(n-1);
        System.out.println(n);
    }
    
}
