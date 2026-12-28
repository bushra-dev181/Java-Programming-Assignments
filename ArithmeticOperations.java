package lab02;

import java.util.Scanner;

public class ArithmeticOperations {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter a: ");
int a = input.nextInt();
System.out.print("Enter b: ");
int b = input.nextInt();
System.out.println("Sum = " + (a + b));
System.out.println("Difference = " + (a - b));
System.out.println("Product = " + (a * b));
System.out.println("Quotient = " + (a / b));
System.out.println("Remainder = " + (a % b));
    }
}
