package PATTERNS;
public class function {
    public static void main(String[] args) {

        // Part 1:Normal call
         System.out.println("Part :1  Normal Call");
         System.out.println("Hello");

         // Function call
         addition();

         System.out.println("Bye");
        
      
    // Part 2 : Function with parameters
    System.out.println("Part 2 :Function with parameters");
    
    additionParams(10,20);
    additionParams(20,30);

    // Part 3 : Function return value 
    System.out.println( "Part 3 : Function return value");
    int sum = additionReturn( 30, 40);
    System.out.println(sum);
    }
    
    public static void additionParams(int a, int b){
        int sum = a + b;
        System.out.println(sum);
    }

    // fuction defination
    public static void addition(){
        int a =10;
        int b=5;

        int c= a+b;
        System.out.println(c);

    }

    
    
}
