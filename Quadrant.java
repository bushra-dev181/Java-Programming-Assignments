package conditions;

import java.util.Scanner;

public class Quadrant {
public static void main(String[] args) {

    int x, y;



    Scanner input = new Scanner(System.in);



    System.out.println("Enter x coordinate");

    x = input.nextInt();



    System.out.println("Enter y coordinate");

    y = input.nextInt();



    if (x > 0 && y > 0) {

        System.out.println("The point lies in First Quadrant");

    }

    else if (x < 0 && y > 0) {

        System.out.println("The point lies in Second Quadrant");

    }

    else if (x < 0 && y < 0) {

        System.out.println("The point lies in Third Quadrant");

    }

    else if (x > 0 && y < 0) {

        System.out.println("The point lies in Fourth Quadrant");

    }

    else {

        System.out.println("The point lies on an axis");

    }
}
}
