package com.karan.learn;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1. Add\n2. Subtract\n3. Multiply\n4. Divide\n5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 5) { running = false; continue; }

            System.out.print("a: "); int a = sc.nextInt();
            System.out.print("b: "); int b = sc.nextInt();

            try {
                double result = switch (choice) {
                    case 1 -> calc.add(a, b);
                    case 2 -> calc.subtract(a, b);
                    case 3 -> calc.multipy(a, b);
                    case 4 -> calc.divide(a, b);
                    default -> { System.out.println("Invalid"); yield Double.NaN; }
                };
                if (!Double.isNaN(result)) System.out.println("Result: " + result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
        System.out.println("Bye!");
    }
}