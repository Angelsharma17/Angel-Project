package STRING;

import java.util.Scanner;
// take string input from user
// print each character of string in new line

public class stringops {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String str = scn.nextLine();
        printChars(str);
        scn.close();
    }
    public static void printChars(String str) {
        for(int i=0; i<str.length(); i++){
            System.out.println(str.charAt(i));
        }
    }
}
