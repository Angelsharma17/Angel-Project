package RECURSION;
import java.util.Scanner;

public class dec {
    // doin work while stack is building
    //descending order
    public static void main(String [] args){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        PD(n);

        scn.close();
    }
    public static void PD (int n){
        if (n==0){
            return;
        }
        System.out.println(n);
        PD(n-1);
    }
    
}
