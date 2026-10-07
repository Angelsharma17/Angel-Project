package ARRAYS.questions;

public class book {
    public static void main(String [] args) {
        
        int n = 4;
        System.out.println("number of books" + " " + n);
        int m = 2;
        System.out.println("number of students" +" " + m);
        int [] arr ={ 12,34,67,90};
        int maxPages = 0;

        for(int i =0; i< arr.length; i++){
            
        }
        int a = arr[i];
        int b= arr[i+1];
        a+b = arr[i],arr[i+1];
        b+a = arr[i+1], arr[i];
        if ((b+a)>(a+b)){
            arr[i] = b+a;
            arr[i+1]= a+b;
        } elseif ((a+b)>(b+a)){
            arr[i] = a+b;
            arr[i+1] = b+a;

        }

    }
    
}
