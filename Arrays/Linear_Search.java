/*Q1. Search for an element Completed
Find the index of a given element. Return -1 if it does not exist.
Input: [10, 20, 30, 40, 50], key = 40
Output: 3
-------------------------------------------------------------------------*/ 

// Define a public class (name must match the filename: Linear_Search.java)
public class Linear_Search {

    // Method to search for 'key' in 'arr' and return its index (or -1 if not found)
    public static int Search(int arr[], int key) {

        // Loop through every index of the array from 0 to arr.length - 1
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element matches the target key
            if (arr[i] == key) {
                // Match found: immediately stop and return the current index
                return i;
            }
        }
        // Loop finished without finding the key: return -1 to indicate "not found"
        return -1;
    }

    // Entry point of the program where Java starts execution
    public static void main(String args[]) {
        // Initialize the array to search through
        int arr[] = {10, 20, 30, 40, 50};
        // Set the target value we want to find
        int key = 40;
        // Call the Search method and store the returned index
        int index = Search(arr, key);

        // Check if the returned index is -1 (meaning key was not in the array)
        if (index == -1) {
            // Print a message when the element is not found
            System.out.println("Not found");
        }
        // Otherwise, the element was found at a valid index
        else {
            // Print the index where the key was found
            System.out.println("Index found at: " + index);
        }
    }
}

