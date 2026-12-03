public class linear_search {           // <-- The outer box (matches filename)

    public static int search(...) {    // <-- Helper method
        ...
    }

    public static void main(String[] args) {  // <-- Entry point (where Java starts running)
        ...
    }

}                                      // <-- End of class
-----------------------------------------------------------------------------------------------
When you hit Tab to autocomplete in PowerShell, it adds .\ in front (.\Linear_Search).

javac expects a file path, so javac .\Linear_Search.java works.
java expects a class name (not a path), so .\ breaks it.

Just remove .\ and run:

powershell
java Linear_Search

(No .\ and no .class at the end.) That will print Index found at: 3!
------------------------------------------------------------------------------------------------
cd Arrays
javac Linear_Search.java
java Linear_Search
 
Quick cheat sheet to remember:
Compile: javac FileName.java (with .java)
Run: java FileName (no .java, no .class, no .\)
