package PATTERNS;

// For loop
import java.util.Scanner;

public class Pattern0 {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        int n = var.nextInt();

        for (int i = 1; i <= n; i++) {
            // work star print
            System.out.print("*");
            // prep
            System.out.print("\n");
        }
    }

}
// While loop version of Pattern1.java:
// import java.util.Scanner;

// public class Pattern2 {
//     public static void main(String[] args) {
//         Scanner var = new Scanner(System.in);
//         int n = var.nextInt();

//         int rows= 1;
//         while(rows<=n){
//            System.out.print("*");
//            rows ++;
//           System.out.print("\n");

//         }
//      }
// }
