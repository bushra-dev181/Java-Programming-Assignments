package loops;


public class OddNumbers {
public static void main(String[] args) {

        // Initialize the counter variable starting at 1

        int i = 1;

        System.out.println("Odd numbers from 1 to 10:");

        // Loop runs as long as i is less than or equal to 10

        while (i <= 10) {

            // Check if the number leaves a remainder when divided by 2

            if (i % 2 != 0) {

                System.out.print(i + " ");

            }

            // Increment the counter to move to the next number

            i++; 

        }

        System.out.println(); // Prints a new line at the end

    }
}
