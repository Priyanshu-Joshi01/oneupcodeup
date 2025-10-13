/**
 * @filename Main.java
 * This file serves as the main driver program to demonstrate various string operations
 * implemented in the MyString class. It allows users to interactively perform operations
 * like append, replace, count words, check palindrome, sort, reverse, etc.
 *
 * Input validation has been added so that when the program expects an integer and the
 * user types a non-integer (for example a string), the program shows an error message
 * and asks for the input again instead of crashing.
 *
 * @author Priyanshu
 * @class Main
 * @date 2025-10-09
 */

package oneupAssignment1;

import java.util.Scanner;
import oneupAssignment1.MyString;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your string:");
        String userString = scanner.nextLine();

        MyString myString = new MyString(userString);
        myString.Printstring();

        boolean running = true;

        while (running) {
            // Choices of operation
            System.out.println("\nChoose an Operation");
            System.out.println("1. Append");
            System.out.println("2. CountWords");
            System.out.println("3. Replace");
            System.out.println("4. isPalindrome");
            System.out.println("5. Splice");
            System.out.println("6. Split");
            System.out.println("7. the Maximum Repeating Character");
            System.out.println("8. Sort");
            System.out.println("9. Shift");
            System.out.println("10. Reverse");
            System.out.println("11. Print string");
            System.out.println("12. Exit");

            int choice = readIntInRange(scanner, "Enter choice (1-12): ", 1, 12);

            switch (choice) {
                case 1:
                    System.out.println("Enter text to append:");
                    String newstring = scanner.nextLine();
                    System.out.println(myString.append(newstring));
                    break;

                case 2:
                    int wordCount = myString.getcount();
                    System.out.println("Number of words in the string: " + wordCount);
                    break;

                case 3:
                    System.out.println("Enter the word to replace:");
                    String oldword = scanner.nextLine();
                    System.out.println("Enter the word to replace with:");
                    String newword = scanner.nextLine();
                    System.out.println(myString.replace(oldword, newword));
                    break;

                case 4:
                    if (myString.isPalindrome()) {
                        System.out.println("The string is a palindrome.");
                    }
                    else {
                        System.out.println("The string is not a palindrome.");
                    }
                    break;

                case 5:
                    int start = readNonNegativeInt(scanner, "Enter start index: ");
                    int length = readNonNegativeInt(scanner, "Enter length: ");
                    try {
                        System.out.println(myString.splice(start, length));
                    } 
                    catch (IndexOutOfBoundsException e) {
                        System.out.println("Invalid indices for splice: " + e.getMessage());
                    }
                    break;

                case 6:
                    myString.split();
                    break;

                case 7:
                    char maximumRepeatingCharacter = myString.Maximum_Repeating_Character();
                    System.out.println("Maximum repeated character is: " + maximumRepeatingCharacter);
                    break;

                case 8:
                    System.out.println(myString.sort());
                    break;

                case 9:
                    int shiftBy = readAnyInt(scanner, "Enter shift value: ");
                    System.out.println(myString.shift(shiftBy));
                    break;

                case 10:
                    System.out.println(myString.reversestring());
                    break;

                case 11:
                    myString.Printstring();
                    break;

                case 12:
                    System.out.println("Exiting program...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-12.");
                    break;
            }
        }

        scanner.close();
    }

    /** Prompt repeatedly until user enters an integer within [min..max]. */
    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            }
            catch (NumberFormatException e) {
                System.out.println("Wrong input: please enter a valid integer.");
            }
        }
    }

    /**
     * Prompt repeatedly until user enters a non-negative integer (0 or greater).
     */
    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < 0) {
                    System.out.println("Please enter a non-negative integer.");
                    continue;
                }
                return value;
            }
             catch (NumberFormatException e) {
                System.out.println("Wrong input: please enter a valid integer.");
            }
        }
    }

    /** Prompt repeatedly until user enters any integer (can be negative). */
    private static int readAnyInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } 
            catch (NumberFormatException e) {
                System.out.println("Wrong input: please enter a valid integer.");
            }
        }
    }
}
