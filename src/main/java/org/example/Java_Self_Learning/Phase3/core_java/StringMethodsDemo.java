package org.example.Java_Self_Learning.Phase3.core_java;

public class StringMethodsDemo {
    public static void main(String[] args) {
        // Create a sample string
        String text = "Automation Testing";

        // 1. length() → returns number of characters
        System.out.println("Length: " + text.length());
        // Output: 18

        // 2. charAt(index) → returns character at given position
        System.out.println("Character at index 5: " + text.charAt(5));
        // Output: m

        // 3. substring(start, end) → extracts part of string
        System.out.println("Substring (0, 10): " + text.substring(0, 10));
        // Output: Automatio

        // 4. contains() → checks if string has a sequence
        System.out.println("Contains 'Test': " + text.contains("Test"));
        // Output: true

        // 5. equals() → compares two strings (case-sensitive)
        System.out.println("Equals 'Automation Testing': " + text.equals("Automation Testing"));
        // Output: true

        // 6. equalsIgnoreCase() → compares ignoring case
        System.out.println("EqualsIgnoreCase 'automation testing': " + text.equalsIgnoreCase("automation testing"));
        // Output: true

        // 7. toUpperCase() → converts to uppercase
        System.out.println("Uppercase: " + text.toUpperCase());
        // Output: AUTOMATION TESTING

        // 8. toLowerCase() → converts to lowercase
        System.out.println("Lowercase: " + text.toLowerCase());
        // Output: automation testing

        // 9. trim() → removes spaces at start and end
        String padded = "   Selenium   ";
        System.out.println("Trimmed: '" + padded.trim() + "'");
        // Output: 'Selenium'

        // 10. replace() → replaces characters/words
        System.out.println("Replace 'Testing' with 'QA': " + text.replace("Testing", "QA"));
        // Output: Automation QA

        // 11. split() → splits string into array
        String[] words = text.split(" ");
        System.out.println("First word: " + words[0]);
        // Output: Automation
        System.out.println("Second word: " + words[1]);
        // Output: Testing

        // 12. indexOf() → finds position of substring
        System.out.println("Index of 'Test': " + text.indexOf("Test"));
        // Output: 11

        // 13. startsWith() → checks beginning
        System.out.println("Starts with 'Auto': " + text.startsWith("Auto"));
        // Output: true

        // 14. endsWith() → checks ending
        System.out.println("Ends with 'ing': " + text.endsWith("ing"));
        // Output: true
    }
}