/*Q2. Check whether an element exists:-
Instead of returning the index, return true if the element exists
 and false otherwise.

Input: [10, 20, 30, 40], key = 20
Output: true*/ 

// Define the class (must match the filename: Problem02.java)
public class Problem02 {

    // Method that checks if 'key' exists in 'arr' and returns true or false
    public static boolean Search(int arr[], int key) {
        // Go through each element of the array one by one from index 0 to the end
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element matches the target key
            if (arr[i] == key) {
                // Element found: stop searching immediately and return true
                return true;
            }
        }
        // Reached the end without finding the key, so return false
        return false;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Create the array of numbers to search in
        int arr[] = {10, 20, 30, 40};
        // Set the target value to look for
        int key = 40;

        // Call Search() and store its boolean result (true or false)
        boolean found = Search(arr, key);
        // Print the result to the console
        System.out.println(found);
    }
}
