/*Find the largest element in an array:- 

Traverse the entire array and find the largest element.

Input: [10, 80, 30, 90, 50]

Output: 90
------------------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem09.java)
public class Problem09 {
    // Method to find and return the largest element in 'arr' (Time: O(n), Space: O(1))
    public static int Largest(int arr[]){
        // Start 'MinInfin' at the smallest possible int value so the very first comparison updates it
        int MinInfin = Integer.MIN_VALUE;
        // Loop through every element of the array from index 0 to arr.length - 1
        for(int i=0; i<arr.length; i++){
            // Check if the current element is strictly greater than our largest value seen so far
            if(arr[i] > MinInfin){
                // Update 'MinInfin' to hold this new larger element
                MinInfin = arr[i];
            }
        }
        // After checking every element, return the largest number found
        return MinInfin;
    }

    // Entry point where Java begins executing the program
    public static void main(String args[]){
        // Create the input array of integers
        int arr[] = {10, 80, 30, 90, 50};
        // Call Largest(arr) and store the returned maximum value
        int largestNum = Largest(arr);
        // Print the largest number (90)
        System.out.print(largestNum);
    }
}

/*
----------------------------------------------------------------------------------
LOGIC BUILDING: How to think before coding (The "Current Champion" idea)

1. Think like a human:
   - Imagine 5 players step up one by one: [10, 80, 30, 90, 50], and you want the strongest one.
   - You can only look at ONE number at a time, so you keep a "champion" variable (MinInfin)
     that remembers the biggest number seen SO FAR.

2. Step-by-step mental flow (Dry Run on [10, 80, 30, 90, 50]):
   - Start: champion = -infinity (Integer.MIN_VALUE) — nobody holds the belt yet.
   - i = 0 -> see 10: Is 10 > -infinity? YES -> new champion = 10
   - i = 1 -> see 80: Is 80 > 10?        YES -> new champion = 80
   - i = 2 -> see 30: Is 30 > 80?        NO  -> champion stays 80
   - i = 3 -> see 90: Is 90 > 80?        YES -> new champion = 90
   - i = 4 -> see 50: Is 50 > 90?        NO  -> champion stays 90
   - Loop ends -> whoever holds the belt at the end (90) is the largest element!

3. Key takeaway:
   - Never return inside the loop! You cannot know a number is the largest in the whole array
     until every single element has had a chance to challenge the current champion.

----------------------------------------------------------------------------------
CONCEPT NOTE: What is Integer.MIN_VALUE (and Integer.MAX_VALUE)?

1. Why do we need it?
   - In Java, an 'int' uses 32 bits of memory, so it cannot store actual infinity (-∞ or +∞).
   - Instead, Java's built-in 'Integer' helper class gives two ready-made constants for the
     lowest and highest numbers an 'int' can ever hold:
       • Integer.MIN_VALUE = -2,147,483,648  (-2^31) -> acts like -∞ for int
       • Integer.MAX_VALUE =  2,147,483,647  (2^31 - 1) -> acts like +∞ for int

2. Why not just start with 0 (int MinInfin = 0)?
   - Suppose the array has only negative numbers: {-10, -5, -20}.
   - If you start at 0, none of {-10, -5, -20} is greater than 0, so your code would
     wrongly return 0 (a number not even in the array!) instead of -5.
   - Starting at Integer.MIN_VALUE guarantees that ANY valid int in the array (even negative
     numbers) will replace it!

3. Rule of thumb in DSA:
   - Finding the MAXIMUM / LARGEST  -> initialize tracker with Integer.MIN_VALUE
   - Finding the MINIMUM / SMALLEST -> initialize tracker with Integer.MAX_VALUE
----------------------------------------------------------------------------------
*/
