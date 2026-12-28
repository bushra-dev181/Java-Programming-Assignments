package loops;

import java.util.Scanner;

public class VowelConsonant {
public static void main(String[] args) {

        // Create a Scanner object to read user input

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a character: ");

        // Read the first character of the entered string

        char ch = scanner.next().charAt(0);

        // Convert to lowercase to make the check simpler

        char lowerCh = Character.toLowerCase(ch);

        // Check if the character is a vowel

        if (lowerCh == 'a' || lowerCh == 'e' || lowerCh == 'i' || lowerCh == 'o' || lowerCh == 'u') {

            System.out.println(ch + " is a vowel.");

        } 

        // Check if the character is a valid alphabet letter (consonant)

        else if (lowerCh >= 'a' && lowerCh <= 'z') {

            System.out.println(ch + " is a consonant.");

        } 

        // If it's not a letter at all

        else {

            System.out.println("Error: " + ch + " is not a valid alphabet.");

        }

        

        // Close the scanner

        scanner.close();

    }
}
