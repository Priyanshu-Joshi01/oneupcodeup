/**
 * @filename MyString.java
 * This file defines the Mystring class which performs various string operations
 * such as append, replace, count words, check palindrome, splice, split, 
 * find maximum repeating character, sort, shift, and reverse.
 * 
 * @author Priyanshu Joshi
 * @class Mystring
 * @description The Mystring class is a user-defined representation of a string 
 *              that encapsulates common string manipulation functionalities. 
 *              
 */
package oneupAssignment1;

public class MyString {
    private String data;

    // Default constructor
    public MyString() {
        this.data = "";
    }

    // Parameterized constructor
    public MyString(String string) {
        this.data = string;
    }

    // Convert object to string
    @Override
    public String toString() {
        return this.data;
    }

    // Print current string
    public void Printstring() {
        System.out.println("The value stored in Mystring is: " + this.data);
    }

    // Append another string to data
    public String append(String newstring) {
        this.data = this.data + " " + newstring;
        return this.data;
    }

    // Overloaded method to handle integer input
    public String append(int number) {
        this.data = this.data + " " + number;
        return this.data;
    }

    // Count number of words in data
    public int getcount() {
        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < data.length(); i++) {
            char current_character = data.charAt(i);
            if (current_character != ' ' && !inWord) {
                inWord = true;
                count++;
            } 
            else if (current_character == ' ') {
                inWord = false;
            }
        }
        return count;
    }

    // Replace old word with new word
    public String replace(String oldword, String newword) {
        String result = "";
        String temp = "";

        for (int i = 0; i < data.length(); i++) {
            char character_variable = data.charAt(i);

            if (character_variable != ' ') {
                temp = temp + character_variable;
            } 
            else {
                if (temp.equals(oldword)) {
                    result = result + newword + " ";
                }

                else {
                    result = result + temp + " ";
                }
                temp = "";
            }
        }

        if (temp.equals(oldword)) {
            result += newword + " ";
        } 
        else if (!temp.isEmpty()) {
            result += temp + " ";
        }

        this.data = result.trim();
        return this.data;
    }

    // Check if data is palindrome
    public boolean isPalindrome() {
        String text = data.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Splice (remove) substring from start index for given length
    public String splice(int start, int length) {
        if (start < 0 || start >= data.length()) {
            System.out.println("Invalid start index!");
            return this.data;
        }
        String result = "";
        for (int i = 0; i < data.length(); i++) {
            if (i < start || i >= start + length) {
                result += data.charAt(i);
            }
        }
        this.data = result;
        return this.data;
    }

    // Split the data and print words
    public void split() {
        String word = "";
        System.out.println("Splitted string:");
        for (int i = 0; i < data.length(); i++) {
            char current_character = data.charAt(i);
            if (current_character != ' ') {
                word = word + current_character;
            } 
            else {
                System.out.println(word);
                word = "";
            }
        }
        if (word.length() > 0) {
            System.out.println(word);
        }
    }

    // Find maximum repeating character

    public char Maximum_Repeating_Character() {
        int maximumCount = 0;
        char getMaximum_Repeating_Character = ' ';
        for (int i = 0; i < data.length(); i++) {
            if (data.charAt(i) == ' ') {
                continue;
            }
            int count = 0;
            for (int j = 0; j < data.length(); j++) {
                if (data.charAt(i) == data.charAt(j))
                    count++;
            }
            if (count > maximumCount) {
                maximumCount = count;
                getMaximum_Repeating_Character = data.charAt(i);
            }
        }
        return getMaximum_Repeating_Character;
    }

    // Sort string alphabetically
    public String sort() {
        char[] arr = data.toCharArray();

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        this.data = new String(arr); // store back sorted data
        return this.data; // return it as a String
    }

    // Shift the string by n characters
    public String shift(int shifted_by) {
        int string_length = data.length();
        if (string_length == 0)
            return "";
        shifted_by = shifted_by % string_length;
        this.data = data.substring(shifted_by) + data.substring(0, shifted_by);
        return this.data;
    }

    // Reverse the string
    public String reversestring() {
        String reverse = "";
        for (int i = data.length() - 1; i >= 0; i--) {
            reverse += data.charAt(i);
        }
        this.data = reverse;
        return this.data;
    }

}