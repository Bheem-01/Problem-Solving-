// /*Q6. Print all the indices of an element:- Find and print every index
//  at which the given element exists.

// Input: [10, 20, 30, 20, 40, 20], key = 20
// Output: 1, 3, 5
// Hint: Print the index instead of returning it immediately.
// -------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem06.java)
public class Problem06 {

    // Use 'void' since this method prints multiple indices directly instead of returning one value
    // Time Complexity: O(n) — checks every element; Space Complexity: O(1)
    public static void index(int arr[], int key) {
        // Loop through every index of the array from 0 to arr.length - 1
        for (int i = 0; i < arr.length; i++) {
            // Check if the element at current index 'i' matches the target key
            if (arr[i] == key) {
                // Print the matching index on the same line separated by a space (do not return early)
                System.out.print(i + " ");
            }
        }
        // Move the cursor to a new line after finishing the loop
        System.out.println();
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Initialize the input array (20 appears at indices 1, 3, and 5)
        int arr[] = {10, 20, 30, 20, 40, 20};
        // Set the target value whose indices we want to print
        int key = 20;
        // Print the label on the same line before listing the indices
        System.out.print("Element occurred at: ");
        // Call index() to print every matching index
        index(arr, key);
    }
}
// -----------------------------------------------------------------------------------
/*1. Understanding the Problem

Before writing the code, we need to understand what the question is actually asking.

We are not being asked to:

Find only the first occurrence of the element.

Find only the last occurrence of the element.

Count how many times the element appears.

Instead, we need to find and print the index of every matching element in the array.

This means we cannot stop searching after finding the first match. We must traverse the entire array.

2. How to Think Before Writing the Code

Step 1: What information do I need?

To solve this problem, I need two things:

An array in which I will search.

A key that represents the element I am searching for.

Therefore, my method will accept two parameters:

public static void index(int arr[], int key)

Step 2: How will I check every element?

Imagine checking every element manually, starting from the first element and moving towards the last element.

Since we need to visit every element, we can use a for loop.

for(int i = 0; i < arr.length; i++){
    
}

This process is called array traversal.

Step 3: How will I identify a matching element?

At every index, I need to compare the current element with the target element.

If both values are equal, it means a match has been found.

if(arr[i] == key){
    
}

Here:

i represents the current index.

arr[i] represents the value at the current index.

key represents the element we are searching for.

Step 4: What should I do when I find a match?

Since the question asks us to print the index, we simply print i.

if(arr[i] == key){
    System.out.print(i + " ");
}

We print i instead of arr[i] because we want the position of the matching element, not its value.

Step 5: Should I stop after finding the first match?

No, because the same element may appear multiple times in the array.

If we use return i, the method will terminate immediately after finding the first occurrence (assuming an int return type).

Instead, we use System.out.print() so that the index is displayed and the loop continues searching for other occurrences.

Step 6: Do I need a counter variable?

No.

A counter is required when we want to count how many times an element appears.

In this problem, we only need to print the matching indices. Therefore, there is no need to maintain a counter or create another array.

Step 7: What should be the return type?

Since the method only prints the matching indices and does not send any value back to the calling method, we use void as the return type.

 Why Print Instead of Return?

This is the most important concept in this problem.

return

System.out.print()

Terminates the method immediately.

Allows the method to continue executing.

Sends a value back to the caller when used with a value.

Displays a value on the console.

Useful for finding the first occurrence.

Useful for displaying all occurrences.

If we write the following inside an int method:

if(arr[i] == key){
    return i;
}

The method will return index 1 as soon as it finds the first match. It will never reach indices 3 and 5.

However, if we write:

if(arr[i] == key){
    System.out.print(i + " ");
}

The method prints index 1 and continues searching. It eventually prints indices 3 and 5 as well.

7. Difference Between Similar Linear Search Problems

Problem

Logic

When to Stop

First occurrence

Return the first matching index.

After the first match.

Last occurrence

Store the latest matching index.

After complete traversal.

Count occurrences

Increment a counter for every match.

After complete traversal.

Print all indices

Print the index whenever a match is found.

After complete traversal.

Second occurrence

Return the index when the counter becomes 2.

After the second match.

Kth occurrence

Return the index when the counter becomes K.

After the Kth match.

All these problems are variations of Linear Search. The main difference is what we do after finding a matching element.

8. Time and Space Complexity

Time Complexity: O(n)

We must traverse the entire array because the target element may appear multiple times, including at the last index.

If the array contains n elements, we perform n comparisons regardless of how many matches are found.

Best Case: O(n)

Average Case: O(n)

Worst Case: O(n)

Space Complexity: O(1)

We are not creating any additional array or data structure to store the matching indices.

The auxiliary space remains constant regardless of the size of the input array.

*/ 