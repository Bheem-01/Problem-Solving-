/*Q8. Find the Kth occurrence of an element

Given an element and a number K, return the index of its Kth occurrence. Return -1 if it does not occur K times.

Input: [10, 20, 20, 30, 20], key = 20, k = 3

Output: 4
Hint: This is a generalized version of question 7.
------------------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem08.java)
public class Problem08 {

    // Method to find the index of the Kth occurrence of 'key' in 'arr' (or -1 if fewer than K occurrences)
    // Time Complexity: O(n) — scans array once; Space Complexity: O(1)
    public static int kth_Occurrence(int arr[], int key, int k) {
        // Track how many times we have seen 'key' so far
        int counter = 0;

        // Traverse the array from index 0 to the end
        for (int i = 0; i < arr.length; i++) {
            // Check if the current element matches the target key
            if (arr[i] == key) {
                // Increment counter each time we find 'key'
                counter = counter + 1;
            }
            // As soon as the count reaches K, we have found the Kth occurrence
            if (counter == k) {
                // Stop searching and return the current index
                return i;
            }
        }

        // Loop finished before finding K occurrences of 'key', so return -1
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]) {
        // Initialize the input array (20 appears at indices 1, 2, and 4)
        int arr[] = {10, 20, 20, 30, 20};
        // Set the element to search for
        int key = 20;
        // Specify which occurrence we want (3rd occurrence)
        int k = 3;

        // Call kth_Occurrence() and print the returned index (4)
        System.out.println(kth_Occurrence(arr, key, k));
    }
}

/* Learning a New Concept: Generalization

Generalization means converting a solution that works for one specific requirement into a solution that works for multiple requirements.

Specific Solution

if(counter == 2){
    return i;
}

This solution only finds the second occurrence.

Generalized Solution

if(counter == k){
    return i;
}
    
Understanding the Problem

Before writing the code, we need to understand what K actually represents.

K tells us which occurrence of the target element we need to find.

Value of K

Required Occurrence

1

First occurrence

2

Second occurrence

3

Third occurrence

4

Fourth occurrence

K

Kth occurrence

This problem is a generalized version of the second occurrence problem (Q7).

Instead of always searching for the second occurrence, we are allowing the caller to decide which occurrence to find.

2. Connecting the Problem With Previous Knowledge

In the second occurrence problem, we used the following condition:

if(counter == 2){
    return i;
}

If we wanted to find the third occurrence, we could write:

if(counter == 3){
    return i;
}

Similarly, for the fourth occurrence:

if(counter == 4){
    return i;
}

However, writing separate methods for every occurrence is unnecessary.

Instead of hardcoding a particular number, we can introduce a variable called k.

if(counter == k){
    return i;
}

Now, the same method can find the first, second, third, or any positive Kth occurrence.

This concept is called Generalization.

3. How to Think Before Writing the Code

Step 1: What information do I need?

To solve this problem, I need three things:

arr[] — The array in which I will search.

key — The element I am searching for.

k — The occurrence number I want to find.

Since the question asks me to return an index, the return type should be int.

public static int kth_Occurrence(int arr[], int key, int k){

}

Step 2: How will I remember the number of occurrences?

Imagine searching the array manually. Every time I encounter the target element, I need to remember how many times I have seen it.

Therefore, I need a counter variable.

int counter = 0;

Initially, the counter is zero because no element has been checked.

The counter should be initialized outside the loop so that its value is preserved throughout the traversal.

Step 3: How will I search through the array?

I need to visit the elements one by one, starting from the first index.

Therefore, I will use a single for loop.

for(int i = 0; i < arr.length; i++){

}

There is no need for a nested loop because only one traversal is required.

Step 4: How will I identify a matching element?

At every index, I need to compare the current element with the target key.

if(arr[i] == key){

}

Here:

i represents the current index.

arr[i] represents the element at the current index.

key represents the target element.

Step 5: What should I do when I find a matching element?

Whenever the current element matches the key, it means another occurrence has been found.

Therefore, I increase the counter by one.

if(arr[i] == key){
    counter = counter + 1;
}

The counter helps me keep track of the number of occurrences found so far.

Step 6: How will I know that I have reached the required occurrence?

I already know the occurrence number I need to find because it is provided through the variable k.

Therefore, I simply compare the counter with k.

if(counter == k){
    return i;
}

For example, if K is 3:

Counter

K

Condition

Action

0

3

False

Continue searching

1

3

False

Continue searching

2

3

False

Continue searching

3

3

True

Return the current index

The moment the counter becomes equal to K, the required occurrence has been found.

Step 7: Should I return the counter, K, or the index?

This is an important distinction.

Variable

Purpose

counter

Number of occurrences found so far

k

Required occurrence number

i

Current index in the array

key

Target element

arr[i]

Current element

The question asks for the index of the Kth occurrence, not the occurrence count or the target element.

Therefore, we write:

return i;

This also terminates the method immediately because there is no need to search further.

Step 8: What if the element does not occur K times?

Suppose we have the following input:

int arr[] = {10, 20, 20, 30, 20};
int key = 20;
int k = 4;

The element 20 appears only three times.

Therefore, the counter will never reach 4.

After checking the entire array, we return:

return -1;

This indicates that the required occurrence does not exist.

*/ 