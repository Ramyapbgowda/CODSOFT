package com.codesoft;

import java.util.Scanner;

public class NumberGuessingGame 
{
public static void main(String[] args) 
{

    Scanner sc = new Scanner(System.in);
    int totalScore = 0;
    String playAgain = "yes";   

    System.out.println(" Welcome to the Number Guessing Game!");
    int low = 1;
    int high = 100;  

    while (playAgain.equalsIgnoreCase("yes")) 
    {
        int numberToGuess = (int)(Math.random() * (high - low + 1)) + low;
        int maxAttempts = 7;
        int attempts = 0;
        boolean guessedCorrect = false;
        System.out.println("\nGuess a number between " + low + " and " + high + "!");
        System.out.println("You have " + maxAttempts + " attempts to guess the number!");

        while (attempts < maxAttempts)
        {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();
            attempts++;

            if (guess == numberToGuess) 
            {
                System.out.println(" Correct Guess! Well done!");
                guessedCorrect = true;

                int scoreThisRound = (maxAttempts - attempts + 1) * 10;
                totalScore += scoreThisRound;

                System.out.println(" Score this round: " + scoreThisRound);
                break;
            } 
            else if (guess > numberToGuess)
            {
                System.out.println("Too High!");
            } 
            else
            {
                System.out.println("Too Low!");
            }
        }

        if (!guessedCorrect)
        {
            System.out.println(" Out of attempts! The number was: " + numberToGuess);
            System.out.println(" Score this round: 0");
        }
        System.out.println("\nYour Total Score so far: " + totalScore);
        System.out.print("Do you want to play another round? (yes/no): ");
        playAgain = sc.next();
    }

    System.out.println("\nGAME OVER!");
    System.out.println("Your Final Score: " + totalScore);
    System.out.println("Thanks for playing! ");
}

}
