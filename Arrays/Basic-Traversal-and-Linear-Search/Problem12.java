/*Q13. Count elements greater than a given key

Input: [10, 20, 30, 40, 77, 50], key = 25

Output: 3
---------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem12.java)
public class Problem12 {
    // Method to count how many elements in 'arr' are strictly greater than 'key' (Time: O(n), Space: O(1))
    public static int Greater(int arr[], int key){
        // Start a counter at 0 to keep track of matching elements
        int counter = 0;
        // Loop through every element in the array from index 0 to arr.length - 1
        for(int i = 0; i < arr.length; i++){
            // Check if the current element is strictly greater than 'key'
            if(arr[i] > key){
                // Element is greater than 'key', so increase the count by 1
                counter = counter + 1;
            }
        }
        // After scanning the whole array, return the total count
        return counter;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]){
        // Initialize the input array (30, 40, 50, and 77 are greater than 25)
        int arr[] = {10, 20, 30, 40, 50, 77};
        // Set the threshold value to compare each element against
        int key = 25;
        // Call Greater(arr, key) and print the total count (4)
        System.out.print("Elements greater than key are: " + Greater(arr, key));
    }
    
}
