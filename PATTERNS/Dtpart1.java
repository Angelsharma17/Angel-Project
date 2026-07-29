package PATTERNS;
public class Dtpart1 {
    public static void main(String[] args) {

        byte b = 10;
        short sh = 20;
        int in = 30;
        long ln = 40;

        // b = sh; ( not possible cuz the size of byte is 1 byte and th size of short is
        // 2 bytes, you cant store 2bytes in 1 byte)
        // b = in;
        // b =ln;
        sh = b;
        // sh=in;
        // sh=ln;
        System.out.println(sh);
        in = b;
        in = sh;
        // in=ln;
        ln = b;
        ln = sh;
        ln = in;

        // PART2
        b = (byte) 10;
        b = 127;
        b = (byte) 128;
        System.out.println(b);

        // PART 3
        in = 1000000000;
        // in= 10000000000;
        ln = 10000000000L;
        System.out.println(ln);

        // PART 4
        sh = 32000;

        // PART 5
        // float f= 5.5 ;
        float f = 5.5f;
        System.out.println(f);

        double db = 6.5;

        // PART 6
        in = (int) f;
        System.out.println(in);
        f = in;
        System.out.println(f);

        // PART7
        boolean bit = true;
        // bit = 1;
        // bit =0;
        if (bit) {
            System.out.println(" hello");
        } else {
            System.out.println("bye");
        }
        bit = false;
        if (bit) {
            System.out.println(" hello");
        } else {
            System.out.println("bye");
        }
        if (in > 0) {
            System.out.println("greater");
        } else {
            System.out.println("lesser or equal");
        }

        // PART 8
        char ch = 'a';
        ch = 99;
        System.out.println(ch);

        // ch = 64000;
        // System.out.println(ch);
        ch = (char) (ch + 2);
        System.out.println(ch);

       // ch = 68000;
        ch = (char)68000;
        System.out.println(ch);

        // PART 9
        System.out.println( 10 + 20 + "hello" + 10 + 20);
        System.out.println(2 + ' ' + 5);
        System.out.println(2 +" "+ 5);
        System.out.println("hello" + '\t' + "world");
        System.out.println("hello" + "\t" + "world");

        
        


    }
    

}
