/*Find the smallest element:- 
Input: [10, 80, 3, 90, 50]
Output: 3
----------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem10.java)
public class Problem10 {
    // Method to find and return the smallest element in 'arr' (Time: O(n), Space: O(1))
    public static int Smallest(int arr[]){
        // Initialize 'key' to the largest possible int (+infinity) so the very first element replaces it
        int key = Integer.MAX_VALUE;
        // Loop through every element in the array from index 0 to arr.length - 1
        for(int i=0; i<arr.length; i++){
            // Check if our current smallest value ('key') is greater than the current element (arr[i] is smaller)
            if(key > arr[i]){
                // Found a smaller number: update 'key' to this new smallest element
                key = arr[i];
            }
        }
        // After checking every element, return the smallest number found
        return key;
    }

    // Entry point where Java starts executing the program
    public static void main(String args[]){
        // Initialize the input array of integers
        int arr[] = {10, 80, 3, 90, 50};
        // Call Smallest(arr) directly inside print() and display the result (3)
        System.out.print("The smallest element is: " + Smallest(arr));
    }
}

/*
----------------------------------------------------------------------------------------
WORKFLOW & DRY RUN (Input: [10, 80, 3, 90, 50]):
- Start: key = Integer.MAX_VALUE (2,147,483,647)
- i = 0 -> arr[0] = 10 : Is MAX_VALUE > 10? YES -> key becomes 10
- i = 1 -> arr[1] = 80 : Is 10 > 80?        NO  -> key stays 10
- i = 2 -> arr[2] = 3  : Is 10 > 3?         YES -> key becomes 3
- i = 3 -> arr[3] = 90 : Is 3 > 90?         NO  -> key stays 3
- i = 4 -> arr[4] = 50 : Is 3 > 50?         NO  -> key stays 3
- Loop ends -> returns 3!
----------------------------------------------------------------------------------------
*/
