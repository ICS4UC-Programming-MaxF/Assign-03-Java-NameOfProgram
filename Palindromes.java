/**
 * Finds all ways to split a string into palindromes, using recursion.
 * Extra: cleans the input, counts the splits, finds the longest
 * palindrome, and keeps asking for strings until the user enters "q".
 *
 * @author MFROB
 * @version 1.1
 * @since 2026-12-09
 */

import java.util.Scanner;

final class Palindromes {

    private Palindromes() {
        // Prevent instantiation
    }

    // Checks recursively whether text is a palindrome.
    // Base case: 0 or 1 characters is always a palindrome.
    // Recursive case: compare the outside characters, then check
    // the text with the first and last characters removed.
    static boolean isPalindrome(final String text) {
        // Base case: nothing left to compare
        if (text.length() <= 1) {
            return true;
        }
        // Outside characters differ, so it cannot be a palindrome
        if (text.charAt(0) != text.charAt(text.length() - 1)) {
            return false;
        }
        // Outside characters match, so check the middle part
        return isPalindrome(text.substring(1, text.length() - 1));
    }

    // Builds every palindrome split of the remaining text, recursively.
    // "soFar" holds the pieces already chosen, separated by two spaces.
    static String split(final String remaining, final String soFar) {
        // Base case: the whole string has been split into palindromes
        if (remaining.isEmpty()) {
            return soFar.trim() + "\n";
        }
        String result = "";
        // Try every possible first piece, shortest to longest
        for (int len = 1; len <= remaining.length(); len++) {
            final String piece = remaining.substring(0, len);
            // Only keep going if this piece is a palindrome
            if (isPalindrome(piece)) {
                // Recursive case: split whatever is left over
                result += split(remaining.substring(len),
                        soFar + piece + "  ");
            }
        }
        return result;
    }

    // Finds all palindromes of someString.
    static String findAllPalindromes(final String someString) {
        return "All palindromes of \"" + someString + "\" are:\n"
                + split(someString, "");
    }

    // EXTRA: Removes spaces and punctuation and makes everything
    // lowercase, so "A man, a plan" is treated as "amanaplan".
    static String cleanString(final String text) {
        String cleaned = "";
        for (int index = 0; index < text.length(); index++) {
            final char letter = text.charAt(index);
            // Keep only letters and digits
            if (Character.isLetterOrDigit(letter)) {
                cleaned += Character.toLowerCase(letter);
            }
        }
        return cleaned;
    }

    // EXTRA: Counts how many palindrome splits there are, recursively,
    // without building the strings.
    static int countSplits(final String remaining) {
        // Base case: one finished split
        if (remaining.isEmpty()) {
            return 1;
        }
        int total = 0;
        for (int len = 1; len <= remaining.length(); len++) {
            // Only count splits that start with a palindrome piece
            if (isPalindrome(remaining.substring(0, len))) {
                total += countSplits(remaining.substring(len));
            }
        }
        return total;
    }

    // EXTRA: Finds the longest palindrome hiding inside the text.
    static String longestPalindrome(final String text) {
        String longest = "";
        // Check every substring from start (inclusive) to end (exclusive)
        for (int start = 0; start < text.length(); start++) {
            for (int end = start + 1; end <= text.length(); end++) {
                final String piece = text.substring(start, end);
                if (piece.length() > longest.length()
                        && isPalindrome(piece)) {
                    longest = piece;
                }
            }
        }
        return longest;
    }

    // EXTRA: Tells the user whether the whole string is a palindrome.
    static String wholeStringMessage(final String text) {
        if (isPalindrome(text)) {
            return "The whole string is a palindrome.";
        }
        return "The whole string is not a palindrome.";
    }

    // The starting function.
    // Keeps asking for strings until the user types q.
    public static void main(final String[] args) {
        final Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.print("Enter a string (q to quit): ");
            final String userString = input.nextLine().trim();

            if (userString.equalsIgnoreCase("q")) {
                // Sentinel value entered, so stop the loop
                running = false;
            } else {
                final String cleaned = cleanString(userString);
                // Error case: nothing usable was entered
                if (cleaned.isEmpty()) {
                    System.out.println("Please enter at least one letter"
                            + " or digit.\n");
                } else {
                    System.out.print(findAllPalindromes(cleaned));
                    System.out.println("Number of splits: "
                            + countSplits(cleaned));
                    System.out.println("Longest palindrome: "
                            + longestPalindrome(cleaned));
                    System.out.println(wholeStringMessage(cleaned) + "\n");
                }
            }
        }
        System.out.println("Done.");
        input.close();
    }
}