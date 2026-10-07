package STRING.questions;

public class strstrcomp {
    public static void main(String [] args){
        String str = "aaabbccds";
        int occurence = 1;
        for(int i =0; i< str.length()-1; i++){
            if( str.charAt(i) == str.charAt(i+1)) {
                occurence++;
            }else{ 
                System.out.print(str.charAt(i));
                if(occurence>1){
                    System.out.print(occurence);
                }
                occurence = 1;
            }
        }
           System.out.print(str.charAt(str.length()-1));
           if( occurence>1){
            System.out.print(occurence);
           }
        }
    }
    

