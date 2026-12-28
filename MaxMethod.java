package functions;

import java.util.Scanner;

public class MaxMethod {
static int max(int num1, int num2) {
    return num1 > num2 ? num1 : num2;
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter num1: ");
int num1 = input.nextInt();
System.out.print("Enter num2: ");
int num2 = input.nextInt();
System.out.println("Max is: " + max(num1, num2));
    }
}
