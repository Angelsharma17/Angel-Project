package FUNCTIONS;

public class demo {
     static int val =20; // global variable
    public static void main(String[] args) {
        // FUNCTION CALLS
        // Types of functions

        addition();
        System.out.println(" fxn w/oparameters");

        additionParameters(10,20);
        additionParameters(30,40);
        System.out.println(" fxn w parameters");

        int one = 10;
        int two = 20;
        int result = Scopes( one , two);
        System.out.println(result);
        System.out.println(" fxn variable scope");

        System.out.println(val);
        int val = 200; // local variable
        System.out.println(val);
        System.out.println(demo.val); // accessing global variable using class name
        int answer = GlobalScopes(one);
        System.out.println(answer);
        System.out.println(" global variable scope");

        if (one< two){
            int three = 30;
            System.out.println(three);
            System.out.println(" block scope");
        }
        System.out.println(one + "," + two);
        Swap(one, two);
        System.out.println(one + "," + two);
        System.out.println("fxn pass by value");
    }
    // FUNCTION DEFINATIONS

    // Function with parameters
    
    public static void additionParameters(int a, int b){
        int sum = a + b;
        System.out.println(sum);
    }
    //Function without parameters  
     
      public static void addition(){
        int a = 10;
        int b = 20;
        int c = a+b;
        System.out.println(c);
    }
    // Function with return type


    // function variable scope 

    public static int Scopes(int one , int another){
        int sum = one + another;
        return sum;

    }
    // Global variable scope
    
    public static int GlobalScopes(int one){
        int sum = one + val ;
        return sum;
    }
    // pass by value
    public static void Swap(int one, int two){
        System.out.println("before swap " + one + "," + two);
        int temp = one;
        one = two;
        two = temp;
        System.out.println("after swap " + one + "," + two);
    }
    

    


    
}
