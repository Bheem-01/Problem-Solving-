Before starting: Understand the basic pattern
Binary Search visualization

Key = 80

010

Start
120

 
230

 
340

 
450

Mid
560

 
670

 
780

 
890

End

Start0

Mid4

End8


50 is smaller than 80. Eliminate the left half, including mid. Previous
Step 1 of 3
Next

int mid = start + (end - start) / 2;


Remember these three fundamental conditions for an ascending sorted array:
Condition	Action
arr[mid] == key	Element found
arr[mid] < key	Search the right half
arr[mid] > key	Search the left half

Time Complexity: O(log n)

Space Complexity: O(1) for iterative Binary Search.