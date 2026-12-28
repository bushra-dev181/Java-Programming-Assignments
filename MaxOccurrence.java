package loops;

import java.util.Scanner;

public class MaxOccurrence {
public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter numbers: ");

        // Read the very first number

        int number = scanner.nextInt();

        // If the first number is 0, the program exits immediately

        if (number == 0) {

            System.out.println("No numbers were entered except 0.");

            scanner.close();

            return;

        }

        // Initialize variables using the first number as per the hint

        int max = number;

        int count = 1;

        // Loop to read the rest of the numbers until 0 is hit

        while (true) {

            number = scanner.nextInt();

            // Break the loop if the input ends with 0

            if (number == 0) {

                break;

            }

            // Compare the subsequent number with max

            if (number > max) {

                max = number;   // Assign new maximum

                count = 1;      // Reset occurrence count to 1

            } else if (number == max) {

                count++;        // Increment count if it matches the current maximum

            }

        }

        scanner.close();

        // Display results matching the required output format

        System.out.println("The largest number is " + max);

        System.out.println("The occurrence count of the largest number is " + count);

    }
}
