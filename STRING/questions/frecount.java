package STRING.questions;

public class frecount {
    public static void main(String[] args) {
        String str = "aaabacB";
        int counter = 0;
        int maxcount = 0;
        char c = ' ' ;

        while (counter < str.length()) {
            int count = 0;
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(counter) == str.charAt(i)) {
                    count++;

                }
            }
              // System.out.print(str.charAt(counter) + " " + count);
            
            if (count > maxcount) {
                maxcount = count;
                c = str.charAt(counter);
            }
            counter++;
             System.out.print(c  + " " + maxcount);
            }
            System.out.print(c  + " " + maxcount);
           // System.out.print(c);
           // System.out.print(maxcount);
        

    }

}
