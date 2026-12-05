/*Q4. Find the last occurrence of an element:-
Instead of finding the first occurrence, find the index where the element appears for the
 last time.

Input: [10, 20, 30, 20, 40, 20], key = 20

Output: 5
Hint: Should you immediately return the index when you find the element?*/ 
//------------------------------APPROACH 01:------------------------------------
 
public class Problem04 {
    public static int search(int arr[], int key){
        int occured = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == key){
                occured = i;
                
            }

         }
         return occured;
        
    }

    public static void main(String args[]){
        int arr[] = {10, 20, 30, 20, 40, 20};
        int key = 20;
        int result = search(arr, key);
        System.out.println(result);
    }
}




/*
Approach 1: Walk left → right, and keep overwriting your answer

Imagine walking from box 0 to the last box holding a sticky note:

Before you start, write -1 on the sticky note (meaning "haven't found it yet").
Check each box from left to right.
Every time you see key, don't stop — erase the old number on your sticky note and write the current box number.
Keep going all the way to the very last box.
After the loop ends, return whatever is on your sticky note.
If key appeared multiple times, the sticky note was overwritten each time, so it holds the last index.
If key never appeared, the sticky note still says -1.
Approach 2: Walk right → left (backwards)

Flip the question around:

The last occurrence from the left is just the first occurrence from the right!

Start at the very last box (index length - 1) and step backwards one by one down to box 0.
The moment you find key, stop immediately and return that index.
If you finish checking box 0 and never found it, return -1.

Why Approach 2 is neat: In the worst case both are O(n), but Approach 2 can stop early when the match is near the end, while Approach 1 always visits every element.

Edge cases to keep in mind before you code
What if key is at index 0? If you use Approach 2 (backwards), make sure your loop includes 0 and doesn't stop early at 1.
What if key appears only once? Both approaches still return that one index.
What if key isn't there at all? Both return -1.*/ 