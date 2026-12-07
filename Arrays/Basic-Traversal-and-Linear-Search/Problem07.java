/*Q7. Find the second occurrence of an element:-
Return the index where the element appears for the second time.
 Return -1 if it occurs fewer than two times.

Input: [10, 20, 30, 20, 40, 20], key = 20
Output: 3
Hint: Combine the logic of counting and searching.
------------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem07.java)
public class Problem07 {

    // Method to find the index of the second occurrence of 'key' in 'arr' (or -1 if fewer than 2)
    // Time Complexity: O(n) — scans left to right; Space Complexity: O(1)
    public static int Second_Occurrence(int arr[], int key) {
        // Track how many times 'key' has been seen so far
        int counter = 0;

        // Loop through the array from index 0 to the end
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element matches the target key
            if (arr[i] == key) {
                // Increase counter by 1 on each match
                counter = counter + 1;
                // Check if this match is the 2nd time we have seen 'key'
                if (counter == 2) {
                    // Second occurrence found: immediately return its index
                    return i;
                }
            }
        }

        // Finished scanning without seeing 'key' twice, so return -1
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Initialize the input array (20 appears first at index 1, and second at index 3)
        int arr[] = {10, 20, 30, 20, 40, 20};
        // Set the target element to look for
        int key = 20;
        // Call Second_Occurrence() and print the returned index (3)
        System.out.println(Second_Occurrence(arr, key));
    }
}

// ------------------------------------------------------------------------------------

/*Remember this simple rule throughout your DSA journey:

return is for giving the answer to the program.

System.out.println() is for showing the answer to the human.

How to Think Before Writing the Code

Step 1: What information do I need?

To solve this problem, I need an array to search through and a key that represents the target element.

Since the question asks me to return an index, the return type of my method should be int.

public static int Second_Occurrence(int arr[], int key){

}

Step 2: How will I remember how many times the element has appeared?

Suppose I am manually checking the array. Whenever I encounter the element 20, I need to remember whether it is the first or second time I have seen it.

Therefore, I need a counter variable.

int counter = 0;

Initially, the counter is zero because we have not checked any element yet.

The counter must be declared outside the loop so that its value is preserved throughout the traversal. If we declare it inside the traversal loop, it will reset to zero in every iteration.

Step 3: How will I check every element?

We need to visit the elements one by one, starting from index 0.

Therefore, we use a single for loop.

for(int i = 0; i < arr.length; i++){

}

There is no requirement for a nested loop because we are not comparing different elements with each other.

Step 4: How will I identify a matching element?

At every index, we compare the current element with the key.

if(arr[i] == key){

}

Here:

i represents the current index.

arr[i] represents the value at the current index.

key represents the target element.

Step 5: What should I do when I find a match?

Whenever the current element matches the key, it means we have found another occurrence.

Therefore, we increase the counter by one.

if(arr[i] == key){
    counter = counter + 1;
}

We can also write counter++ instead of counter = counter + 1.

The counter now helps us identify which occurrence we have reached.

Counter

Meaning

0

No occurrence found

1

First occurrence found

2

Second occurrence found

3

Third occurrence found

Step 6: How will I know that I have found the second occurrence?

The moment the counter becomes 2, we know that the current element is the second occurrence.

Therefore, we introduce another if condition.

if(counter == 2){
    return i;
}

This condition is placed inside the matching condition because we only need to check it whenever we find another occurrence.

The combined logic becomes:

if(arr[i] == key){

    counter = counter + 1;

    if(counter == 2){
        return i;
    }
}

Step 7: Should I return the counter or the index?

The question asks for the position of the second occurrence, not the number of occurrences.

counter tells us how many times the element has appeared.

i tells us the position of the current element.

Therefore, we must write:

return i;

Once the second occurrence is found, there is no need to continue searching.

Step 8: What if the element does not appear twice?

Consider the following array:

int arr[] = {10, 20, 30, 40, 50};

Here, the element 20 appears only once. Therefore, the counter will never become 2.

After completing the entire traversal, we return -1 to indicate that the second occurrence does not exist.

return -1;

This statement must be placed outside the loop because we should only conclude that the second occurrence does not exist after checking the entire array.

Difference Between Frequency Counting and Second Occurrence

Both problems use a counter, but their objectives are different.

Frequency Counting

if(arr[i] == key){
    counter++;
}

After completing the traversal:

return counter;

The objective is to find the total number of occurrences. Therefore, we must check every element.

Second Occurrence

if(arr[i] == key){

    counter++;

    if(counter == 2){
        return i;
    }
}

The objective is to find the position of the second occurrence. Therefore, we can stop as soon as we find it.

Property

Frequency Counting

Second Occurrence

Uses a counter

Yes

Yes

Uses linear traversal

Yes

Yes

Returns

Total count

Matching index

Stopping condition

End of array

Counter becomes 2 or array ends

If target does not exist

Return 0

Return -1

8. Common Mistakes to Avoid

Mistake 1: Declaring the Counter Inside the Loop

for(int i = 0; i < arr.length; i++){

    int counter = 0;
}

The counter will reset to zero during every iteration, preventing us from remembering previous occurrences.

Always initialize the counter outside the traversal loop.

Mistake 2: Using Unnecessary Nested Loops

We only need to traverse the array once. Using nested loops introduces unnecessary complexity and may cause repeated comparisons.

Mistake 3: Hardcoding the Target Element

Incorrect:

if(arr[i] == 20)

Correct:

if(arr[i] == key)

Using the key parameter makes the method reusable for any target element.

Mistake 4: Returning the Counter Instead of the Index

Incorrect:

if(counter == 2){
    return counter;
}

This will always return 2 whenever the second occurrence is found.

Correct:

if(counter == 2){
    return i;
}

Mistake 5: Placing return -1 Inside the Loop

Returning -1 inside the loop may terminate the method before the remaining elements have been checked.

We should return -1 only after the entire traversal is completed without finding the second occurrence.

9. Time and Space Complexity

Time Complexity: O(n)

In the worst case, we may need to traverse the entire array to find the second occurrence or determine that it does not exist.

Best Case: O(1) — when the first two elements match the key.

Average Case: O(n).

Worst Case: O(n) — when the second occurrence is at the end or does not exist.

Space Complexity: O(1)

We only use a counter and a loop variable. No additional array or data structure is required.

The auxiliary space remains constant regardless of the size of the input array.*/ 
