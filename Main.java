/**
 * @filename Main.java
 * This file serves as the main driver program to demonstrate various string and number operations
 * implemented in the Operation class. It allows users to interactively perform operations like
 * counting palindromes, Fibonacci number, snake_case to camelCase conversion, consonant count,
 * binary-to-decimal conversion, prime check, number-to-words conversion, and more.
 * 
 * @author Priyanshu Joshi
 */
package oneupAssignment2;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean k = true;

        while (k) {
            System.out.println("""
                    Choose an operation
                    1. Count Unique Palindromes
                    2. Fibonacci Sequence – Nth Number
                    3. Snake Case to Camel Case Conversion
                    4. Count Consonants in a String
                    5. Binary to Decimal Conversion
                    6. Expand Characters in a String
                    7. Character Frequency in a String
                    8. Prime Number Checker
                    9. Number to Words Converter
                    10. Longest Substring Without Repeating Characters
                    11. Exit
                    Enter your choice (1–11): """);
            int choice;

            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter an integer between 1–11.");
                sc.nextLine();
                continue;
            }

            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter string: ");
                    String userInput = sc.nextLine();
                    List<String> result = new ArrayList<>();
                    Operation.generateUniquePalindromes(userInput, "", 0, result);
                    System.out.println("Unique palindromic substrings: " + result);
                    System.out.println("Count: " + result.size());
                    break;

                case 2:
                    System.out.print("Enter position in Fibonacci sequence: ");
                    try {
                        int position = sc.nextInt();
                        System.out.println("Element at position " + position + " is: " +
                                Operation.Nth_Fibonacci_Sequence_Element(position));
                    } catch (InputMismatchException e) {
                        System.out.println("ERROR: Please enter a valid integer.");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    System.out.print("Enter snake_case string: ");
                    String snake = sc.nextLine();
                    System.out.println("CamelCase: " + Operation.snakeToCamel(snake));
                    break;

                case 4:
                    System.out.print("Enter string to count consonants: ");
                    String userStr = sc.nextLine();
                    System.out.println("Number of consonants: " + Operation.countConsonants(userStr));
                    break;

                case 5:
                    System.out.print("Enter binary number: ");
                    try {
                        long binary = sc.nextLong();
                        System.out.println("Decimal value: " + Operation.binaryToDecimal(binary));
                    } catch (InputMismatchException e) {
                        System.out.println("ERROR: Invalid binary number.");
                        sc.nextLine();
                    }
                    break;

                case 6:
                    System.out.print("Enter string (character followed by its frequency): ");
                    String expInput = sc.nextLine();
                    System.out.println("Expanded string: " + Operation.Expand_user_string(expInput));
                    break;

                case 7:
                    System.out.print("Enter string to compress: ");
                    String compInput = sc.nextLine();
                    System.out.println("Compressed form: " + Operation.Compressed_string_form(compInput));
                    break;

                case 8:
                    System.out.print("Enter number to check: ");
                    try {
                        int num = sc.nextInt();
                        System.out.println(Operation.Check_if_number_is_Prime(num));
                    } catch (InputMismatchException e) {
                        System.out.println("ERROR: Invalid integer input.");
                        sc.nextLine();
                    }
                    break;

                case 9:
                    System.out.print("Enter number to convert to words: ");
                    try {
                        int number = sc.nextInt();
                        System.out.println("In words: " + Operation.convertNumber(number));
                    } catch (InputMismatchException e) {
                        System.out.println("ERROR: Invalid number input.");
                        sc.nextLine();
                    }
                    break;

                case 10:
                    System.out.print("Enter string: ");
                    String inputStr = sc.nextLine();
                    System.out.println("Length of longest substring without repeating characters: " +
                            Operation.longestUniqueSubstr(inputStr));
                    break;

                case 11:
                    System.out.println("Exiting the program. Thank you!");
                    k = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1–11.");
            }
        }
        sc.close();
    }
}
