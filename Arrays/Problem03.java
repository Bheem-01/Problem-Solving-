/*Q3. Find the first occurrence of an element:- 
If an element appears multiple times, return the index where
it appears for the first time.

Input: [10, 20, 30, 20, 40], key = 20

Output: 1*/ 

// Define the class (name matches the filename: Problem03.java)
public class Problem03 {

    // Method to find the index of the first occurrence of 'key' in 'arr' (or -1 if not found)
    public static int search(int arr[], int key) {
        // Traverse the array from left to right (index 0 to the last index)
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element equals the target key
            if (arr[i] == key) {
                // Return immediately on the very first match so later duplicates are skipped
                return i;
            }
        }
        // Key was not found anywhere in the array, so return -1
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Initialize the array (contains duplicate 20s at index 1 and index 3)
        int arr[] = {10, 20, 30, 20, 40};
        // Set the target value to search for
        int key = 20;
        // Call search() and store the index of the first occurrence
        int occurrence = search(arr, key);
        // Print the resulting index (1)
        System.out.println(occurrence);
    }
}
