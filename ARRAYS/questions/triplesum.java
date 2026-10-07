package ARRAYS.questions;

public class triplesum {
    // target sum triplet
    public static void main(String[] args){
        int [] arr ={5,7,9,1,2,4,6,8,3};
        sort(arr);
        int target =10;
        for(int i =0; i< arr.length -1; i++){
            int left = i+1;
            int right = arr.length-1;
            while(left<right){
                int sum = ( arr[i]+ arr[left] + arr[right]);
                if(sum==target){
                    System.out.println(arr[i] + " " + arr[left] + " " + arr[right]);
                    left++;
                    right--;
                }else if (sum>target){
                    right--;
                }
                else{
                    left++;
                }
            }
        }
    }
    public static void sort(int[] arr){
        for (int i= 0; i< arr.length-1; i++){
             for (int j =0; j< arr.length-1; j++){
            if (arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }

        }
    }
    
}
