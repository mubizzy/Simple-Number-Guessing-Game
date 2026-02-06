package org.example;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    private final int secretNumber;
    private final int maxAttempts = 5;

    public NumberGuessingGame() {
        Random random = new Random();
        secretNumber = random.nextInt(100) + 1; // 1–100
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts.\n");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");

            // Handle invalid input
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.\n");
                scanner.next(); // clear invalid input
                continue;
            }

            int guess = scanner.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low!\n");
            } else if (guess > secretNumber) {
                System.out.println("Too high!\n");
            } else {
                System.out.println("🎉 Correct! You guessed the number in "
                        + attempts + " attempts.");
                scanner.close();
                return;
            }
        }

        System.out.println("❌ Game over! The correct number was: " + secretNumber);
        scanner.close();
    }
}
