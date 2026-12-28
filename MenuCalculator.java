package conditions;

import java.util.Scanner;

public class MenuCalculator {
public static void main(String[] args) {

      int num1, num2, choice;

      Scanner input = new Scanner(System.in);

      System.out.println("Enter first number");

      num1 = input.nextInt();

     System.out.println("Enter second number");

     num2 = input.nextInt();

     System.out.println("1. Addition");

     System.out.println("2. Subtraction");

     System.out.println("3. Multiplication");

     System.out.println("4. Division");

     System.out.println("Enter your choice");

     choice = input.nextInt();

     switch (choice) {

         case 1:

           System.out.println("Result = " + (num1 + num2));

           break;

         case 2:

           System.out.println("Result = " + (num1 - num2));

           break;

         case 3:

           System.out.println("Result = " + (num1 * num2));

           break;

         case 4:

           System.out.println("Result = " + (num1 / num2));

           break;

         default:

           System.out.println("Invalid choice");

     }

 }
}
