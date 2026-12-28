package conditions;

import java.util.Scanner;

public class TriangleAngles {
public static void main(String[] args) {

      int a, b, c;

      Scanner input = new Scanner(System.in);

      System.out.println("Enter first angle");

    a = input.nextInt();

    System.out.println("Enter second angle");

    b = input.nextInt();

    System.out.println("Enter third angle");

    c = input.nextInt();

    if (a > 0 && b > 0 && c > 0 && a + b + c == 180) {

        System.out.println("Triangle can be formed");

    }

    else {

        System.out.println("Triangle cannot be formed");

    }

}
}
