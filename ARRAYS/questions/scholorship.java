package ARRAYS.questions;

import java.util.Scanner;

public class scholorship {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.println("No. of students");
        int N = scn.nextInt();
        System.out.println("no. of discount coupons");
        int M = scn.nextInt();
        System.out.println("No. of coupons needed by per student to awail scholorship");
        int X = scn.nextInt();
        System.out.println("No. of paid coupons");
        int Y = scn.nextInt();

        int stuGetFull = M/X;
        int remStu = N - stuGetFull;
        int coupnRem = M % X;
       // int coupnUsed = M - coupnRem;

        if (N == stuGetFull) {
            System.out.println("Students getting full scholorship" + " " + N);
        }
        while (remStu > 1) {
            coupnRem = coupnRem + Y;
            if (coupnRem >= X) {
                int mediator = coupnRem / X;
                stuGetFull = stuGetFull + mediator;
                remStu = remStu - mediator;
                
            }
            System.out.println(" Students getting full scholorship" + " " + stuGetFull);
        }

        scn.close();
    }
}
