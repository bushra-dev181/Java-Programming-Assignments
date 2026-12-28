package conditions;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.println("Enter a number");
int num = input.nextInt();
boolean prime = num > 1;
for (int i = 2; i <= num / i; i++) {
    if (num % i == 0) {
        prime = false;
        break;
    }
}
if (prime) {
    System.out.println("Prime number");
} else {
    System.out.println("Not a prime number");
}
    }
}
