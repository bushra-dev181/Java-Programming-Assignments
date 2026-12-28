package lab01;

import java.util.Scanner;

public class RectangleAreaPerimeter {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter width: ");
int width = input.nextInt();
System.out.print("Enter length: ");
int length = input.nextInt();
int area = length * width;
System.out.println("AREA = " + area);
int perimeter = 2 * (length + width);
System.out.println("PERIMETER = " + perimeter);
    }
}
