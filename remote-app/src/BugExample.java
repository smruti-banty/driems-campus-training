public class BugExample {

    public static void main(String[] args) {
        int a, b;
        a = b = 5;
        greet();            // 1st method call
        int result = addNumbers(5, 3);  // 2nd method call
        System.out.println("Result: " + result);

        printSquare(4);     // 3rd method call (this one has a bug)
    }

    // Method 1
    public static void greet() {
        System.out.println("Hello! Welcome to the program.");
    }

    // Method 2
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // Method 3 (BUG INSIDE)
    public static void printSquare(int x) {
        // BUG: Should be x * x, but it's incorrectly using + instead of *
        int square = x * x;  // <-- BUG here
        System.out.println("Square of " + x + " is: " + square);
    }
}
