package lab02;

import java.util.Scanner;

public class AgeEligibility {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter age: ");
int age = input.nextInt();
if (age >= 18) {
    System.out.println("Eligible");
} else {
    System.out.println("Not Eligible");
}
    }
}
