package lab01;

import java.util.Scanner;

public class ReverseFiveDigits {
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
int reversed = digit5 * 10000 + digit4 * 1000 + digit3 * 100 + digit2 * 10 + digit1;
System.out.println("Reversed number = " + reversed);
    }
}
