package lab01;

import java.util.Scanner;

public class SeparateDigits {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter a five digit number: ");
int number = input.nextInt();
int digit5 = number % 10;
number = number / 10;
int digit4 = number % 10;
number = number / 10;
int digit3 = number % 10;
number = number / 10;
int digit2 = number % 10;
number = number / 10;
int digit1 = number % 10;
number = number / 10;
System.out.println("Digit 1 = " + digit1);
System.out.println("Digit 2 = " + digit2);
System.out.println("Digit 3 = " + digit3);
System.out.println("Digit 4 = " + digit4);
System.out.println("Digit 5 = " + digit5);

    }
}
