package functions;

import java.util.Scanner;

public class SortThreeNumbers {
static void displaySortedNumbers(double a, double b, double c) {
    double temp;
    if (a > b) { temp = a; a = b; b = temp; }
    if (b > c) { temp = b; b = c; c = temp; }
    if (a > b) { temp = a; a = b; b = temp; }
    System.out.println("Sorted numbers: " + a + " " + b + " " + c);
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter three numbers: ");
displaySortedNumbers(input.nextDouble(), input.nextDouble(), input.nextDouble());
    }
}
