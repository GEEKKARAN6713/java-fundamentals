package com.karan.learn;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                int choice = readInt(sc, "Choose: ", 1, 5);

                if (choice == 5) {
                    running = false;
                    continue;
                }

                int a = readInt(sc, "a: ");
                int b = readInt(sc, "b: ");

                try {
                    double result = switch (choice) {
                        case 1 -> calc.add(a, b);
                        case 2 -> calc.subtract(a, b);
                        case 3 -> calc.multiply(a, b);
                        case 4 -> calc.divide(a, b);
                        default -> throw new IllegalStateException("Unexpected choice: " + choice);
                    };
                    System.out.println("Result: " + result);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            System.out.println("Bye!");
        }
    }

    private static void printMenu() {
        System.out.println("""
                \n1. Add
                2. Subtract
                3. Multiply
                4. Divide
                5. Exit""");
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                sc.nextLine();
            }
        }
    }

    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            int value = readInt(sc, prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.printf("Please enter a number between %d and %d.%n", min, max);
        }
    }
}