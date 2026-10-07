package ARRAYS.questions;

public class removeele {
    public static void main(String[] args) {
        int[] nums = { 3, 2, 2, 3 };
        int val = 3;
        int k = removeElement(nums, val);
        display(nums,k);
        

    }

    public static int removeElement(int[] nums, int val) {
        int k = 0;
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != val) {
                nums[k] = nums[j];
                k++;
            }

        }

        return k;

    }

    public static void display(int[] nums, int k) {
        for (int i = 0; i <= nums.length - 1; i++) {
            System.out.print(nums[i] + " ");
        }
       // System.out.println();
    }

}
