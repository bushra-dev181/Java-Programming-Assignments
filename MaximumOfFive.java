package conditions;

import java.util.Scanner;

public class MaximumOfFive {
public static void main(String[] args) {

    int a, b, c, d, e, max;

    Scanner input = new Scanner(System.in);

    System.out.println("Enter first number");

    a = input.nextInt();

    System.out.println("Enter second number");

    b = input.nextInt();

    System.out.println("Enter third number");

    c = input.nextInt();

     System.out.println("Enter fourth number");

     d = input.nextInt();

     System.out.println("Enter fifth number");

     e = input.nextInt();

     max = a;

     if (b > max) {

         max = b;

     }

     if (c > max) {

         max = c;

     }

     if (d > max) {

         max = d;

     }

     if (e > max) {

         max = e;

     }

     System.out.println("Maximum number is " + max);

 }
}
