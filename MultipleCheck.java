package conditions;

import java.util.Scanner;

public class MultipleCheck {
public static void main(String[] args) {

        int num1, num2;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter first number");

        num1 = input.nextInt();

        System.out.println("Enter second number");

        num2 = input.nextInt();

        if (num1 % num2 == 0) {

            System.out.println("First number is a multiple of second number");

        }

        else {

          System.out.println("First number is not a multiple of second number");

      }

  }
}
