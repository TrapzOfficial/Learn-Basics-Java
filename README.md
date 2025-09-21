Getting Started with Java

Java is a powerful, object-oriented programming language widely used for building applications, from web apps to Android apps. This guide will help you get started step by step.

1. Install Java

Before you can write Java programs, you need to install the Java Development Kit (JDK).

Windows / Mac / Linux:

Download JDK from Oracle Official Site
 or OpenJDK
.

Install the JDK.

Verify installation by opening a terminal or command prompt and typing:

java -version
javac -version


You should see the installed Java version.

2. Set Up an IDE

You can write Java code in:

VS Code with the Java Extension Pack

IntelliJ IDEA (Community Edition)

Eclipse IDE

These IDEs provide autocomplete, debugging, and project management features.

3. Write Your First Java Program

Create a file called HelloWorld.java:

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!"); // Prints to console
    }
}

Run the program:

Open terminal in the directory of HelloWorld.java.

Compile:

javac HelloWorld.java


Run:

java HelloWorld


You should see:

Hello, World!

4. Variables and Data Types

Java has strongly typed variables.

Example:

public class VariablesExample {
    public static void main(String[] args) {
        String name = "Rootless";
        int age = 25;
        boolean isDeveloper = true;

        System.out.println("My name is " + name);
        System.out.println("Age: " + age);
        System.out.println("Developer? " + isDeveloper);
    }
}


Data types:

int → integers

double → floating numbers

boolean → true/false

char → single characters

String → text

5. Control Flow
If-Else:
int age = 18;

if (age >= 18) {
    System.out.println("You are an adult.");
} else {
    System.out.println("You are a minor.");
}

Loops:

For loop:

for (int i = 1; i <= 5; i++) {
    System.out.println("Iteration " + i);
}


While loop:

int i = 1;
while (i <= 5) {
    System.out.println("Iteration " + i);
    i++;
}

6. Methods (Functions)
public class MethodsExample {
    public static void main(String[] args) {
        greet("Rootless");
    }

    public static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }
}

7. Arrays
public class ArrayExample {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};

        for (int num : numbers) {
            System.out.println(num);
        }
    }
}

8. Object-Oriented Programming (OOP)
public class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void introduce() {
        System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
    }
}

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Rootless", 25);
        p1.introduce();
    }
}

9. Exercises to Practice

Simple Calculator – Create a program that takes 2 numbers and performs addition, subtraction, multiplication, and division.

Even/Odd Checker – Check if a number entered by the user is even or odd.

Multiplication Table – Print multiplication table for a number entered by the user.

Array Sum – Calculate the sum of all elements in an array.

Simple Bank Account Class – Create a class BankAccount with methods to deposit, withdraw, and check balance.

10. Useful Resources

Official Java Documentation

Java Tutorial - W3Schools

Learn Java - Codecademy

Java Programming Exercises - HackerRank

Java OOP Tutorial
