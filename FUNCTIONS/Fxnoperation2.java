package FUNCTIONS;
import java.util.Scanner;

public class Fxnoperation2 {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int Sno = sc.nextInt();
        int db = sc.nextInt();
        int result = decimalToAnybase(Sno, db);
        System.out.println(result);
        sc.close();
    }

        public static int decimalToAnybase( int Sno, int db){
            int ans =0;
            int multiplier =1;
            while(Sno!= 0){
            int rem = Sno % db;
            ans = ans + rem * multiplier;
            multiplier = multiplier * 10;
            Sno = Sno / db;
            }

        
        return ans;
        }
    }

    

