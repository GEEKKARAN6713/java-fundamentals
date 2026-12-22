package com.karan.learn;

import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int target = random.nextInt(100) + 1; // 1-100
        int maxAttempts = 7;
        int attempts = 0;
        boolean won = false;
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Guessing Game ===");
        System.out.println("Guess a number between 1 and 100. You have " + maxAttempts + " attempts.");

        while (attempts < maxAttempts && !won) {
            System.out.print("\nAttempt " + (attempts + 1) + "/" + maxAttempts + ": ");

            if (!sc.hasNextInt()) {
                System.out.println("Enter a valid number!");
                sc.next(); // consume invalid input
                continue;
            }

            int guess = sc.nextInt();
            attempts++;

            if (guess < 1 || guess > 100) {
                System.out.println("Out of range! 1-100 only.");
                attempts--; // don't count invalid range
                continue;
            }

            if (guess == target) {
                won = true;
                System.out.println("🎉 Correct! You got it in " + attempts + " attempt(s)!");
            } else if (guess < target) {
                System.out.println("Too low! ↑ Higher.");
            } else {
                System.out.println("Too high! ↓ Lower.");
            }

            int remaining = maxAttempts - attempts;
            if (!won && remaining > 0) {
                System.out.println("Attempts left: " + remaining);
            }
        }

        if (!won) {
            System.out.println("\n😢 Game over! The number was: " + target);
        }

        System.out.print("\nPlay again? (y/n): ");
        String again = sc.next();
        if (again.equalsIgnoreCase("y")) {
            main(args); // simple restart
        } else {
            System.out.println("Thanks for playing!");
        }
        sc.close();
    }
}