/*Binary Search in a descending sorted array:- 

Find the index of an element when the array is sorted in decreasing order.
Input: [90, 80, 70, 60, 50, 40]
Key: 80
Output: 1
-------------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem03.java)
public class Problem03 {
    // Binary Search on a DESCENDING sorted array: returns index of 'key' or -1 (Time: O(log n), Space: O(1))
    public static int BinSea(int arr[], int key){
        // Left boundary starts at index 0 (holds the LARGEST element in a descending array)
        int start = 0;
        // Right boundary starts at the last index (holds the SMALLEST element in a descending array)
        int end = arr.length-1;
        // Variable to store the middle index on each pass
        int mid;
        // Keep searching while at least one unchecked element remains between 'start' and 'end'
        while(start <= end){
            // Calculate the middle index safely without integer overflow
            mid = start + (end - start) / 2;
            // Case 1: Middle element matches 'key' -> found it, return 'mid' immediately
            if(arr[mid] == key){
                return mid;
            }
            // Case 2: Middle element is SMALLER than 'key' -> we need a BIGGER number, which sits on the LEFT
            else if(arr[mid] < key){
                // Move right wall before 'mid' to keep only the LEFT half (where bigger numbers live)
                end = mid - 1;
            }
            // Case 3: Middle element is GREATER than 'key' -> we need a SMALLER number, which sits on the RIGHT
            else{
                // Move left wall past 'mid' to keep only the RIGHT half (where smaller numbers live)
                start = mid + 1;
            
            }
        }
        // Walls crossed (start > end) without finding 'key' -> return -1
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]){
        // Initialize a DESCENDING (decreasing) sorted array
        int arr[] = {90, 80, 70, 60, 50, 40};
        // Set the target value to search for
        int key = 60;
        // Call BinSea(arr, key) and print the returned index (3)
        System.out.print(BinSea(arr, key));
    }
}

/*
-------------------------------------------------------------------------------------------
HOW TO THINK FOR DESCENDING BINARY SEARCH (Zero Memorization!)

1. Picture how numbers are arranged in a descending array:
      LEFT side  <---  [ 90, 80, 70, 60, 50, 40 ]  --->  RIGHT side
   (BIGGER numbers)                                   (SMALLER numbers)

2. Never memorize "< means start = mid + 1". Instead, ask 2 simple questions at `mid`:
   Question A: Is the `key` I want BIGGER or SMALLER than `arr[mid]`?
   Question B: In THIS array, which side (Left or Right) has those numbers?
     • Want BIGGER  (`arr[mid] < key`) -> bigger numbers are on the LEFT  -> go Left:  `end = mid - 1`
     • Want SMALLER (`arr[mid] > key`) -> smaller numbers are on the RIGHT -> go Right: `start = mid + 1`

   Quick comparison table:
   +--------------------+---------------------------+----------------------------+
   | Condition          | Ascending [10, 20, 30...] | Descending [90, 80, 70...] |
   +--------------------+---------------------------+----------------------------+
   | arr[mid] == key    | return mid                | return mid                 |
   | arr[mid] < key     | Go Right: start = mid + 1 | Go Left:  end = mid - 1    |
   | arr[mid] > key     | Go Left:  end = mid - 1   | Go Right: start = mid + 1  |
   +--------------------+---------------------------+----------------------------+

-------------------------------------------------------------------------------------------
DRY RUN 1 (Current main value: key = 60)
Array: [90, 80, 70, 60, 50, 40]
Index:   0   1   2   3   4   5

Pass 1 (start = 0, end = 5):
  • 0 <= 5 is TRUE -> mid = 0 + (5 - 0) / 2 = 2  -->  arr[2] = 70
  • Compare: 70 > 60 (arr[mid] > key) -> we want a smaller number (on the RIGHT)
  • Goes to `else` -> start = mid + 1 = 3  (new window: indices 3..5)

Pass 2 (start = 3, end = 5):
  • 3 <= 5 is TRUE -> mid = 3 + (5 - 3) / 2 = 4  -->  arr[4] = 50
  • Compare: 50 < 60 (arr[mid] < key) -> we want a bigger number (on the LEFT)
  • Goes to `else if` -> end = mid - 1 = 3  (new window: index 3..3)

Pass 3 (start = 3, end = 3):
  • 3 <= 3 is TRUE -> mid = 3 + (3 - 3) / 2 = 3  -->  arr[3] = 60
  • Compare: 60 == 60 (arr[mid] == key) -> MATCH FOUND! Returns 3.

-------------------------------------------------------------------------------------------
DRY RUN 2 (Prompt example: key = 80)

Pass 1 (start = 0, end = 5):
  • mid = 2 -> arr[2] = 70
  • 70 < 80 -> need bigger (LEFT) -> end = mid - 1 = 1  (window: indices 0..1)

Pass 2 (start = 0, end = 1):
  • mid = 0 -> arr[0] = 90
  • 90 > 80 -> need smaller (RIGHT) -> start = mid + 1 = 1  (window: index 1..1)

Pass 3 (start = 1, end = 1):
  • mid = 1 -> arr[1] = 80
  • 80 == 80 -> MATCH FOUND! Returns 1.
-------------------------------------------------------------------------------------------
*/
