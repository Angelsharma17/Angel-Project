package STRING;

public class strbuilder {
    public static void main (String [] args){
        String str = "hello"; // or
        StringBuilder sb = new StringBuilder(str); //StringBuilder sb = new StringBuilder("hello");
        sb.insert(2, "a");
        System.out.println(sb);

        // inserting a character at the end of the string
        sb.insert(sb.length(), 'g');
        System.out.println(sb);

        sb.append("a");
        System.out.println(sb);

        // updating a character at a particular index
        sb.setCharAt(1, 'b');
        System.out.println(sb);

        // deleting a character at a particular index
        sb.deleteCharAt(4);
        System.out.println(sb);

        // converting stringbuilder to string
        String s = sb.toString();
        System.out.println(s);
    }
    
}
