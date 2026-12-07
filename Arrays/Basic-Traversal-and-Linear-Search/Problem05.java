/**Find how many times a particular element appears in the array:-
Input: [10, 20, 30, 20, 40, 20], key = 20
Output: 3

Hint: Introduce a counter variable.
-------------------------------------------------------------------------------------------*/
// Define the class (name must match the filename: Problem05.java)
public class Problem05 {

    // Method to count how many times 'key' appears in 'arr'
    // Time Complexity: O(n) — must check every element; Space Complexity: O(1)
    public static int Appears(int arr[], int key) {
        // Initialize a counter to 0 before scanning (assumes 0 occurrences initially)
        int counter = 0;

        // Loop through every element in the array from index 0 to arr.length - 1
        // Unlike first-occurrence search, we cannot stop early because more matches may appear later
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element matches the target key
            if (arr[i] == key) {
                // Match found: increase the count by 1
                // (Note: use counter = counter + 1 or counter++; avoid counter = counter++ which resets it)
                counter = counter + 1;
            }
        }

        // After checking the entire array, return the total count (returns 0 if key never appeared)
        return counter;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Initialize the input array (20 appears at indices 1, 3, and 5)
        int arr[] = {10, 20, 30, 20, 40, 20};
        // Set the target value whose frequency we want to count
        int key = 20;
        // Call Appears(arr, key) directly inside println and concatenate the result with text
        // (Spaces inside quotes keep words separated in the output)
        System.out.println("Element appears: " + (Appears(arr, key)) + " times");
    }
}

/*Question 1: What information do I need to keep track of?
I need to remember how many times I have encountered the number 20.

Therefore, I need a variable called counter.

Initially, I haven't checked any element, so the counter must be zero.

Question 2: How will I check every element?
I need to visit every element of the array, one by one, from beginning to end.

Since I know the starting and ending positions, I can use a for loop.
Thinking rule: Whenever you need to examine every element of an array, think about array traversal.

Question 4: What should I do when I find a matching element?
Whenever I encounter the key, I need to increase my counter by one.*/ 


