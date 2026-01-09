package Stat;

// sTATIC keyword is used primarily for memory management
// It can be applied to variables, methods, blocks and nested class
// jis par bhi ham static use krenge vo class k part hjaga instance k nhi
// Instance se use na karu class se karu access

public class Test {
    public static void main(String[] args) {
        Pornstar P1 = new Pornstar();
        Pornstar P2 = new Pornstar();
        Pornstar P3 = new Pornstar();
        Pornstar P4 = new Pornstar();

        // Call static method to print total count
        Pornstar.getcount(); // Output: 4
    }
}
