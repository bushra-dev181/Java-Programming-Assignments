package functions;

import java.util.Scanner;

public class MethodCalculator {
static int add(int a, int b) {
    return a + b;
}
static int subtract(int a, int b) {
    return a - b;
}
static int multiply(int a, int b) {
    return a * b;
}
static double divide(int a, int b) {
    return (double) a / b;
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter num1: ");
int num1 = input.nextInt();
System.out.print("Enter num2: ");
int num2 = input.nextInt();
System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division");
System.out.print("Enter choice: ");
int choice = input.nextInt();
switch (choice) {
    case 1: System.out.println("Result = " + add(num1, num2)); break;
    case 2: System.out.println("Result = " + subtract(num1, num2)); break;
    case 3: System.out.println("Result = " + multiply(num1, num2)); break;
    case 4:
        if (num2 != 0) System.out.println("Result = " + divide(num1, num2));
        else System.out.println("Cannot divide by zero!");
        break;
    default: System.out.println("Invalid choice!");
}
    }
}
