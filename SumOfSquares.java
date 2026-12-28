package loops;

import java.util.Scanner;

public class SumOfSquares {
public static void main(String[] args) {

Scanner input = new Scanner(System.in);

  System.out.print("Enter a positive integer n: ");

        int n = input.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            sum = sum + (i * i);

        }

        System.out.println("Sum of squares = " + sum);

   input.close();

    }
}
