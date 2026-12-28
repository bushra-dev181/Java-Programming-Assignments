package conditions;

import java.util.Scanner;

public class SixDigitPalindrome {
public static void main(String[] args) {
    int num, original, reverse;
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a six digit number");
    num = input.nextInt();
    if (num >= 100000 && num <= 999999) {
       original = num;
       reverse = (num % 10) * 100000;
       num = num / 10;

        reverse = reverse + (num % 10) * 10000;
        num = num / 10;
        reverse = reverse + (num % 10) * 1000;
        num = num / 10;
        reverse = reverse + (num % 10) * 100;
        num = num / 10;
        reverse = reverse + (num % 10) * 10;
        num = num / 10;
        reverse = reverse + num;
        System.out.println("Reverse number is " + reverse);
        if (original == reverse) {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not a Palindrome");
        }
    }
}
}
