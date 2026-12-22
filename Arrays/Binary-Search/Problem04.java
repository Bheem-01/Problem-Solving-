/*Order-agnostic Binary Search

Given a sorted array, you do not know whether it is sorted in ascending or
 descending order. Identify the order and then search for the key.
 
Input: [100, 80, 60, 40, 20]
Key: 40
Output: 3*/ 

// Define the class (must match the filename: Problem04.java)
public class Problem04 {

    // Order-Agnostic Binary Search: works on BOTH ascending and descending sorted arrays
    // Time Complexity: O(log n), Space Complexity: O(1)
    public static int BinSea(int arr[], int key) {
        // Safety check: if the array is empty, return -1 immediately
        if (arr.length == 0) {
            return -1;
        }

        // Set left boundary at index 0 and right boundary at the last index
        int start = 0;
        int end = arr.length - 1;

        // Detect sort direction once by comparing the first element with the last element:
        // true  -> Ascending  (e.g. 20 < 100)
        // false -> Descending (e.g. 100 > 20)
        boolean isAscending = arr[start] < arr[end];

        // Keep searching while at least one element remains between 'start' and 'end'
        while (start <= end) {
            // Find the middle index safely (prevents integer overflow)
            int mid = start + (end - start) / 2;

            // If middle element matches 'key', return 'mid' right away (works for any order!)
            if (arr[mid] == key) {
                return mid;
            }

            // Branch 1: Array is sorted in ASCENDING order (bigger numbers on the RIGHT)
            if (isAscending) {
                if (arr[mid] < key) {
                    // Need a bigger number -> move to the RIGHT half
                    start = mid + 1;
                } else {
                    // Need a smaller number -> move to the LEFT half
                    end = mid - 1;
                }
            }
            // Branch 2: Array is sorted in DESCENDING order (bigger numbers on the LEFT)
            else {
                if (arr[mid] < key) {
                    // Need a bigger number -> move to the LEFT half
                    end = mid - 1;
                } else {
                    // Need a smaller number -> move to the RIGHT half
                    start = mid + 1;
                }
            }
        }

        // 'start' crossed past 'end' without finding 'key' -> return -1
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Test 1: Descending sorted array from prompt
        int descArr[] = {100, 80, 60, 40, 20};
        int key = 40;
        System.out.println("Descending array index: " + BinSea(descArr, key)); // Output: 3

        // Test 2: Ascending sorted array using the EXACT same BinSea() method!
        int ascArr[] = {20, 40, 60, 80, 100};
        System.out.println("Ascending array index: " + BinSea(ascArr, key));   // Output: 1
    }
}

/*
----------------------------------------------------------------------------------
DRY RUN — Input: [100, 80, 60, 40, 20], key = 40
Indices:           0    1   2   3   4

Step 0 (Before loop — Detect Order):
  • start = 0, end = 4
  • isAscending = (arr[0] < arr[4]) = (100 < 20) = FALSE  -->  Descending mode!

Pass 1 (start = 0, end = 4):
  • mid = 0 + (4 - 0) / 2 = 2  -->  arr[2] = 60
  • Is 60 == 40? No.
  • Since isAscending is FALSE, enter `else` (Descending branch):
      Is arr[2] < key (60 < 40)? No -> goes to inner `else` -> start = mid + 1 = 3

Pass 2 (start = 3, end = 4):
  • mid = 3 + (4 - 3) / 2 = 3  -->  arr[3] = 40
  • Is 40 == 40? YES!  -->  Returns 3!
----------------------------------------------------------------------------------
*/
