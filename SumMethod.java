package functions;

import java.util.Scanner;

public class SumMethod {
static int sum(int x, int y) {
    return x + y;
}

    public static void main(String[] args) {
System.out.println(sum(10, 20));
System.out.println(sum(100, 200));
Scanner input = new Scanner(System.in);
System.out.print("Enter n1: ");
int n1 = input.nextInt();
System.out.print("Enter n2: ");
int n2 = input.nextInt();
System.out.println("Sum of n1 and n2 = " + sum(n1, n2));
    }
}
