import java.util.Scanner;

// Main class
public class JavaBeginnerExample {

    // Simple User class
    static class User {
        String name;
        int age;

        // Constructor
        User(String name, int age) {
            this.name = name;
            this.age = age;
        }

        // Method to introduce the user
        void introduce() {
            System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create Scanner object to read input

        // 1. Hello World
        System.out.println("=== Hello World ===");
        System.out.println("Welcome to Java programming!");

        // 2. User Input
        System.out.println("\n=== User Input ===");
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine(); // Read a line of text

        System.out.print("Enter your age: ");
        int userAge = scanner.nextInt(); // Read an integer
        scanner.nextLine(); // Consume leftover newline

        System.out.println("Hello " + userName + "! You are " + userAge + " years old.");

        // 3. Simple Calculator
        System.out.println("\n=== Simple Calculator ===");
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));

        // 4. Creating Users
        System.out.println("\n=== User Class Example ===");
        User user1 = new User(userName, userAge);
        User user2 = new User("Alice", 25);
        User user3 = new User("Bob", 30);

        // Introduce users
        user1.introduce();
        user2.introduce();
        user3.introduce();

        // 5. Array of Users
        System.out.println("\n=== Array of Users ===");
        User[] users = {user1, user2, user3};

        // Loop through the array
        for (User u : users) {
            System.out.println(u.name + " - Age: " + u.age);
        }

        scanner.close(); // Close scanner
    }
}
