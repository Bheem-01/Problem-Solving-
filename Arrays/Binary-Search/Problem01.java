/*Search for an element in a sorted array:- 

Given an ascending sorted array and a key, find the index of the key using
 Binary Search. Return -1 if the element is not present.
Input: [10, 20, 30, 40, 50, 60]
Key: 40
Output: 3
----------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem01.java)
public class Problem01 {

    // Binary Search method: returns index of 'key' in sorted 'arr', or -1 if not present
    // Time Complexity: O(log n) — cuts search space in half each step; Space Complexity: O(1)
    public static int BinarySearch(int arr[], int key) {
        // Left boundary starts at the very first index (0)
        int start = 0;
        // Right boundary starts at the very last index (arr.length - 1)
        int end = arr.length - 1;

        // Keep searching as long as the search window has at least 1 element left
        while (start <= end) {
            // Find the middle index between the current 'start' and 'end' walls
            int mid = (start + end )/ 2;

            // Case 1: The middle element itself matches 'key' -> found it!
            if (arr[mid] == key) {
                return mid;
            }
            // Case 2: Middle element is smaller than 'key' -> 'key' must be in the RIGHT half
            if(arr[mid] < key) {
                // Discard the left half (including mid) by moving 'start' right after 'mid'
                start = mid + 1;
            }
            // Case 3: Middle element is greater than 'key' -> 'key' must be in the LEFT half
            else {
                // Discard the right half (including mid) by moving 'end' just before 'mid'
                end = mid - 1;
            }
        }

        // 'start' crossed past 'end' without finding 'key', so element does not exist
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Sorted input array (Binary Search ONLY works on sorted arrays!)
        int arr[] = {10, 20, 30, 40, 50, 60};
        // Target element to find
        int key = 50;

        // Call BinarySearch() and store the returned index
        int result = BinarySearch(arr, key);
        // Print the index (3)
        System.out.println("Element found at index: " + result);
    }
}

/*
----------------------------------------------------------------------------------
VISUAL DRY RUN — Input: [10, 20, 30, 40, 50, 60], key = 40
Indices:                 0   1   2   3   4   5

Initial Walls: start = 0, end = 5

Pass 1 (start = 0, end = 5):
  • Check loop: 0 <= 5 is TRUE
  • mid = 0 + (5 - 0) / 2 = 2  -->  arr[2] = 30
  • Compare: 30 < 40 (arr[mid] < key)
  • Since array is sorted, indices 0, 1, 2 (10, 20, 30) are all too small.
  • Move left wall past mid: start = mid + 1 = 3  (new window: indices 3..5)

Pass 2 (start = 3, end = 5):
  • Check loop: 3 <= 5 is TRUE
  • mid = 3 + (5 - 3) / 2 = 4  -->  arr[4] = 50
  • Compare: 50 > 40 (arr[mid] > key)
  • Indices 4, 5 (50, 60) are too big.
  • Move right wall before mid: end = mid - 1 = 3  (new window: index 3..3)

Pass 3 (start = 3, end = 3):
  • Check loop: 3 <= 3 is TRUE  (<= matters! start == end means 1 last element left)
  • mid = 3 + (3 - 3) / 2 = 3  -->  arr[3] = 40
  • Compare: 40 == 40 (arr[mid] == key)  -->  MATCH FOUND! Returns 3.

(What if key was 45 — not in array?)
  • At Pass 3 (start = 3, end = 3, mid = 3), arr[3] = 40 < 45 -> start becomes 3 + 1 = 4.
  • Next check: 4 <= 3 is FALSE -> walls crossed! Loop exits and returns -1.

KEY POINTS TO REMEMBER FOR REVISION:
1. Why `start + (end - start) / 2` instead of `(start + end) / 2`?
   - Both give the exact same middle index, but `(start + end)` can overflow Java's max int
     limit (2,147,483,647) on very large arrays.
2. Why `mid + 1` and `mid - 1` (never `start = mid` or `end = mid`)?
   - We already checked `arr[mid]` wasn't equal to `key`, so `mid` must be excluded — otherwise
     the loop can get stuck on the same index forever (infinite loop).
----------------------------------------------------------------------------------
*/
