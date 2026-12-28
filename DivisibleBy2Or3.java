package loops;

import java.util.Scanner;

public class DivisibleBy2Or3 {
public static void main(String[] args) {   

        Scanner scanner = new Scanner(System.in);

        // Prompt the user for an integer input

        System.out.print("Enter an integer: ");

        int number = scanner.nextInt();   

        scanner.close();

        // Check divisibility conditions

        if (number % 2 == 0 && number % 3 == 0) {

            System.out.println(number + " is divisible by both 2 and 3.");

        } else if (number % 2 == 0) {

            System.out.println(number + " is divisible by 2.");

        } else if (number % 3 == 0) {

            System.out.println(number + " is divisible by 3.");

        } else {

            System.out.println(number + " is not divisible by 2 or 3.");

        }
}
}
