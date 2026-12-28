package functions;

import java.util.Scanner;

public class FibonacciSeries {
static void print_fab(int n) {
    int first = 0;
    int second = 1;
    for (int i = 1; i <= n; i++) {
        System.out.print(first + " ");
        int next = first + second;
        first = second;
        second = next;
    }
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter n: ");
int n = input.nextInt();
print_fab(n);
    }
}
