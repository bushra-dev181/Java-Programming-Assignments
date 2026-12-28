package functions;

import java.util.Scanner;

public class PowerMethod {
static int cal_power(int x, int y) {
    int result = 1;
    for (int i = 1; i <= y; i++) {
        result *= x;
    }
    return result;
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter x: ");
int x = input.nextInt();
System.out.print("Enter y: ");
int y = input.nextInt();
System.out.println(x + " ^ " + y + " = " + cal_power(x, y));
    }
}
