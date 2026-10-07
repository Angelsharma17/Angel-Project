package STRING.questions;

public class binaryxor {
    public static void main(String[] args) {
        String str1 = "10111";
        String str2 = "10000";
        StringBuilder str3 = new StringBuilder();
        if (str1.length() == str2.length()) {
            for (int i = 0; i < str1.length() && i < str2.length(); i++) {

                if (str1.charAt(i) == str2.charAt(i)) {
                    str3.append('0');
                } else {
                    str3.append('1');
                }
            }

            System.out.println(str3);
        } else {
            System.out.println("length of both strings are not equal");
        }

    }
}
