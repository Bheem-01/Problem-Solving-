/*Q12. Find the first even number:-
 Return the index of the first even number in the array.

Input: [3, 7, 9, 12, 16]

Output: 3
-----------------------------------------------------------------------------------------------*/ 

// Define the class (must match the filename: Problem11.java)
public class Problem11 {
    // Method to find and return the index of the first even number in 'arr' (Time: O(n), Space: O(1))
    public static int EvenIndex(int arr[]){
        // Traverse the array from left to right (index 0 to arr.length - 1)
        for(int i=0; i<arr.length; i++){
            // Use modulo (%) operator: a number is even if dividing by 2 leaves remainder 0
            if(arr[i] % 2 == 0){
                // First even number found: immediately stop and return its index
                return i;
            }
        }
        // Fallback return (required by Java): return -1 if the array contains no even numbers at all
        return -1;
    }

    // Entry point where Java starts running the program
    public static void main(String args[]){
        // Initialize the input array (12 at index 3 is the first even number)
        int arr[] = {3, 7, 9, 12, 16};
        // Call EvenIndex(arr) and print the returned index (added leading space inside " index")
        System.out.print("The first even element is at: " + EvenIndex(arr) + " index");
    }
}

/*
-----------------------------------------------------------------------------------------------
MISTAKE LOG — Points to Remember Next Time

1. Missing `return -1;` after the `for` loop
   • Mistake Made: You only had `return i;` inside `if (arr[i] % 2 == 0)` and closed the method
     right after the loop without a fallback return.
   • Type of Error: Compile-Time Error (`error: missing return statement` /
     `This method must return a result of type int`).
   • What Caused It: Java checks EVERY possible execution path before allowing code to compile.
     If the array had no even numbers (e.g. {3, 7, 9}) or was empty ({}), the `if` condition
     would never become true, the loop would end, and the method would hit `}` without returning
     any `int`!
   • Rule to Remember: Whenever a non-`void` method (`int`, `boolean`, etc.) has a `return`
     inside an `if` or `for` loop, ALWAYS write a fallback `return` (`return -1;` or
     `return false;`) right after the loop ends.

2. Missing space inside `"index"` (minor formatting slip)
   • Mistake Made: `+ EvenIndex(arr) + "index"` printed `3index` with no space.
   • Type of Error: Output Formatting Bug (code compiles, output looks squished).
   • Rule to Remember: Put a leading space inside the quotes (`" index"`) when gluing text
     after a number.
-----------------------------------------------------------------------------------------------
*/
