package theory1;

import java.util.Scanner;

public class InternetBill {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter data: ");
double data = input.nextDouble();
double bill;
if (data < 0) {
    System.out.println("Invalid input");
    return;
} else if (data <= 5) {
    bill = data * 200;
} else if (data <= 10) {
    bill = (5 * 200) + ((data - 5) * 150);
} else {
    bill = (5 * 200) + (5 * 150) + ((data - 10) * 100);
}
System.out.println("Total Monthly Internet Bill = " + bill);
    }
}
