package functions;

import java.util.Scanner;

public class FiveDigitPalindrome {
static boolean check_palindrome(int n) {
    int original = n;
    int reverse = 0;
    while (n > 0) {
        reverse = reverse * 10 + n % 10;
        n /= 10;
    }
    return original == reverse;
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter n: ");
int n = input.nextInt();
if (n < 10000 || n > 99999) {
    System.out.println("Please enter a valid 5-digit number.");
    return;
}
if (check_palindrome(n)) {
    System.out.println("Palindrome");
} else {
    System.out.println("Not Palindrome");
}
    }
}
