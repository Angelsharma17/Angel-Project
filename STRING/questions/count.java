package STRING.questions;

public class count {
    public static void main(String[] args) {
        String str = "IAmACompetetiveProgrammer";
       
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= 'A' && c <= 'Z' ) {
           
                System.out.println();
            }
                System.out.print(c);
            
        }

    

    }

}
