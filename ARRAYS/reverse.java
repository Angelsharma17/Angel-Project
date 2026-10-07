package ARRAYS;

public class reverse {
    // Function to reverse the array
    public static void reverseArray(int[] arr) {
        int low = 0;
        int high= arr.length - 1;

        while (low < high) {
            // Swap the elements at low and high indices
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;

            // Move the pointers towards the center
            low++;
            high--;
        }
    }
    
}
