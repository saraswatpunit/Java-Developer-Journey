import java.util.Scanner;

/**
 * UserInputDemo.java
 * Part of Java Backend Developer Journey
 * Demonstrates reading different data types from user input using Scanner
 */
public class UserInputDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Java User Input Demo ===");

        // 1. Reading a full line (String)
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // 2. Reading an integer (int)
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // 3. Reading a decimal number (double)
        System.out.print("Enter your target package (in LPA): ");
        double targetPackage = scanner.nextDouble();

        // 4. Clearing the leftover newline buffer before nextLine()
        scanner.nextLine();

        // 5. Reading another String after numeric input
        System.out.print("Enter your primary backend stack (e.g., Spring Boot): ");
        String techStack = scanner.nextLine();

        // Display collected input
        System.out.println("\n--- Developer Profile Summary ---");
        System.out.printf("Name: %s | Age: %d | Stack: %s | Target: %.1f LPA%n",
                name, age, techStack, targetPackage);

        scanner.close();
    }
}