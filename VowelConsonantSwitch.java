package loops;

import java.util.Scanner;

public class VowelConsonantSwitch {
public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Prompt user for input

        System.out.print("Enter a character: ");

        char ch = scanner.next().charAt(0);

        scanner.close();

        // Check if the input character is an alphabet letter

        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) { 

            // Switch case to group vowels

            switch (ch) {

                case 'a':

                case 'e':

                case 'i':

                case 'o':

                case 'u':

                case 'A':

                case 'E':

                case 'I':

                case 'O':

                case 'U':

                    System.out.println(ch + " is a Vowel.");

                    break; 

                default:

                    // Since non-alphabets are filtered out, default must be a consonant

                    System.out.println(ch + " is a Consonant.");

                    break;

            }

        } else {

            System.out.println("Error: '" + ch + "' is not a valid alphabetic character.");

        }
}
}
