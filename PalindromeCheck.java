package functions;

import java.util.Scanner;

public class PalindromeCheck {
static int reverse(int number) {
    int reversed = 0;
    while (number != 0) {
        reversed = reversed * 10 + number % 10;
        number /= 10;
    }
    return reversed;
}

static boolean isPalindrome(int number) {
    return number == reverse(number);
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter number: ");
int number = input.nextInt();
if (isPalindrome(number)) {
    System.out.println("It is a palindrome.");
} else {
    System.out.println("It is not a palindrome.");
}
    }
}
