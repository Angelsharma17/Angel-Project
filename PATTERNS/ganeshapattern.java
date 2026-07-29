package PATTERNS;
import java.util.Scanner;

public class ganeshapattern {

    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();
        int nst=n;

        int row=1;
        while( row<=n){
            if ( row==1 ){
            int cst =1;
            while (cst <=nst){
                if (cst ==1 || cst >= nst /2 +1){
                System.out.print("*");
                cst ++;
            }
            }
           } else if ( row== n/2 +1){
                int cst =1;
                while (cst <=nst){
                     System.out.print("*");
                     cst++;
                }
            }else if( row==n){
                    int cst =1;
                    while (cst <=nst){
                         if (cst ==nst || cst <= nst /2 +1){
                         System.out.print("*");
                        cst++;}
                     }
                }
            
            
            System.out.println();
            nst= nst +1;
            row++;
        }
        var.close();
    }

}
