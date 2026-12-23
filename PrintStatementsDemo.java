/**
 * PrintStatementsDemo.java
 * Part of Java Backend Developer Journey
 * Demonstrates standard Java print methods: print(), println(), and printf()
 */
public class PrintStatementsDemo {

    public static void main(String[] args) {
        // 1. println() - Prints text and moves the cursor to a new line
        System.out.println("=== Java Print Statements Demo ===");
        System.out.println("Welcome to the Java Backend Developer Journey!");

        // 2. print() - Prints text without adding a new line
        System.out.print("Loading modules");
        System.out.print("... ");
        System.out.println("Done!");

        // 3. printf() - Formatted printing using format specifiers
        String developerName = "Java Backend Dev";
        int dayCount = 1;
        double progress = 100.0;

        System.out.printf("Developer: %s | Day: %d | Status: %.1f%% Ready%n",
                developerName, dayCount, progress);

        // 4. Escape sequences in print statements
        System.out.println("\nKey Takeaways:");
        System.out.println("\t- println() adds a newline at the end.");
        System.out.println("\t- print() keeps output on the same line.");
        System.out.println("\t- printf() supports clean string formatting.");
    }
}
