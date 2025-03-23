import java.util.Scanner;

public class hangManGame {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String secretWord;
        String suggestion;
        int lifes = 6;

        System.out.println("What is your secret word?");
        secretWord = scan.nextLine().toLowerCase();

        while (!validateWord(secretWord)) {
            System.out.println("Invalid word! Please enter a word with only letters and at least 2 characters long.");
            secretWord = scan.nextLine().toLowerCase();
        }

        System.out.println("Give a suggestion (a hint for the secret word):");
        suggestion = scan.nextLine();

        while (!validateSuggestion(suggestion)) {
            System.out.println("Invalid suggestion! Please enter a valid suggestion.");
            suggestion = scan.nextLine();
        }

        initializeGame(secretWord, suggestion, lifes);

        scan.close();
    }

    public static void initializeGame(String secretWord, String suggestion, int lifes) {
        Scanner scan = new Scanner(System.in);
        char[] letter = new char[0]; 
        int remainingLetters = secretWord.length();

        System.out.println("\n-- Welcome to Hangman Game --");
        System.out.println("Suggestion: " + suggestion);

        while (lifes > 0 && remainingLetters > 0) {
            System.out.println("\nLives remaining: " + lifes);
            printWord(secretWord, letter);

            System.out.println("Give me a letter (Single letter):");
            char guess = scan.nextLine().toLowerCase().charAt(0);

            if (!Character.isLetter(guess)) {
                System.out.println("Invalid input! Please enter a valid letter.");
                continue;
            }

            boolean alreadyGuessed = false;
            for (char c : letter) {
                if (c == guess) {
                    alreadyGuessed = true;
                    break;
                }
            }

            if (alreadyGuessed) {
                System.out.println("You already guessed that letter. Try again!");
                continue;
            }

            letter = addGuessedLetter(letter, guess);

            boolean correctGuess = false;
            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == guess) {
                    correctGuess = true;
                    remainingLetters--;
                }
            }

            if (!correctGuess) {
                lifes--;
                System.out.println("Incorrect guess! You lost a life.");
            }
        }

        if (remainingLetters == 0) {
            System.out.println("\nCongratulations! You guessed the word: " + secretWord);
        } else {
            System.out.println("\nYou ran out of lives! The secret word was: " + secretWord);
        }

        scan.close();
    }

    public static void printWord(String secretWord, char[] letter) {
        for (int i = 0; i < secretWord.length(); i++) {
            boolean found = false;

            for (int j = 0; j < letter.length; j++) {
                if (secretWord.charAt(i) == letter[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.print(secretWord.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }

    public static char[] addGuessedLetter(char[] letter, char guess) {
        char[] newLetterArray = new char[letter.length + 1];
        for (int i = 0; i < letter.length; i++) {
            newLetterArray[i] = letter[i];
        }
        newLetterArray[letter.length] = guess;
        return newLetterArray;
    }

    public static boolean validateWord(String str) {
        if (containsSpecialCharacter(str) || (str.length() < 2)) return false;
        return true;
    }

    public static boolean validateSuggestion(String str) {
        return !str.trim().isEmpty();
    }

    public static boolean containsSpecialCharacter(String str) {
        return str.matches(".*[^a-zA-Z].*");
    }
} 
