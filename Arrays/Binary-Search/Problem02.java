/*Check whether an element exists:- 

Return true if the given element exists in the sorted array; otherwise, return false.
Input: [10, 20, 30, 40, 50]
Key: 30
Output: true*/ 

// Define the class (must match the filename: Problem02.java)
public class Problem02 {
    // Method to check if 'key' exists in sorted 'arr' (Time: O(log n), Space: O(1))
    public static boolean BinSearch(int arr[], int key){
        // Set left boundary at the first index (0)
        int start = 0;
        // Set right boundary at the last index (arr.length - 1)
        int end = arr.length-1;
        // Declare 'mid' to hold the middle index on each pass
        int mid;
        // Keep searching while at least one element remains between 'start' and 'end'
        while(start <= end){
            // Compute the middle index safely (avoids integer overflow)
            mid = start + (end - start)/2;

            // Case 1: The value at 'mid' matches 'key' -> element exists, return true immediately
            if(arr[mid] == key){
                return true;
            }
            // Case 2: Value at 'mid' is smaller than 'key' -> search the RIGHT half
            else if(arr[mid] < key){
                // Move left boundary right past 'mid' to discard the left half
                start = mid + 1;
            }
            // Case 3: Value at 'mid' is larger than 'key' -> search the LEFT half
            else{
                // Move right boundary just before 'mid' to discard the right half
                end = mid - 1;
            }
        }
        // 'start' crossed past 'end' without a match -> element does not exist, return false
        return false;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]){
        // Initialize the ascending sorted array
        int arr[] = {10, 20, 30, 40, 50};
        // Set the target value to check
        int key = 30;
        // Call BinSearch(arr, key) and print true or false
        System.out.print(BinSearch(arr, key));
    }
}

/*
----------------------------------------------------------------------------------
DRY RUN 1 (Your Input — Element Exists):
Array: [10, 20, 30, 40, 50],  key = 30
Index:   0   1   2   3   4

Initial Walls: start = 0, end = 4

Pass 1 (start = 0, end = 4):
  • Check loop: 0 <= 4 is TRUE
  • mid = 0 + (4 - 0) / 2 = 2  -->  arr[2] = 30
  • Compare: arr[2] == key  (30 == 30)  -->  TRUE!
  • Immediately returns true in 1 step (Best Case: O(1)).

----------------------------------------------------------------------------------
DRY RUN 2 (Element Does NOT Exist — e.g. key = 25 on same array):

Pass 1 (start = 0, end = 4):
  • mid = 2  -->  arr[2] = 30
  • 30 > 25  -->  goes to `else` -> end = mid - 1 = 1  (search left half: indices 0..1)

Pass 2 (start = 0, end = 1):
  • mid = 0 + (1 - 0) / 2 = 0  -->  arr[0] = 10
  • 10 < 25  -->  goes to `else if` -> start = mid + 1 = 1  (window: index 1..1)

Pass 3 (start = 1, end = 1):
  • mid = 1 + (1 - 1) / 2 = 1  -->  arr[1] = 20
  • 20 < 25  -->  goes to `else if` -> start = mid + 1 = 2

Next check:
  • start = 2, end = 1  -->  2 <= 1 is FALSE (walls crossed!)
  • Exits `while` loop and hits `return false;`.
----------------------------------------------------------------------------------
*/
