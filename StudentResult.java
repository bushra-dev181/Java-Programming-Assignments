package lab02;

import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter marks1: ");
int marks1 = input.nextInt();
System.out.print("Enter marks2: ");
int marks2 = input.nextInt();
System.out.print("Enter marks3: ");
int marks3 = input.nextInt();
int total = marks1 + marks2 + marks3;
double average = total / 3.0;
System.out.println("Total = " + total);
System.out.println("Average = " + average);
if (average >= 50) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
if (average >= 80) {
    System.out.println("Excellent");
}
    }
}
