package conditions;

import java.util.Scanner;

public class TriangleType {
public static void main(String[] args) {

   int a, b, c;

   Scanner input = new Scanner(System.in);

   System.out.println("Enter first side");

   a = input.nextInt();

   System.out.println("Enter second side");

   b = input.nextInt();

   System.out.println("Enter third side");

   c = input.nextInt();

   if (a == b && b == c) {

     System.out.println("Equilateral Triangle");

      }

      else if (a == b || b == c || a == c) {

          System.out.println("Isosceles Triangle");

      }

      else {

          System.out.println("Scalene Triangle");

      }

  }
}
