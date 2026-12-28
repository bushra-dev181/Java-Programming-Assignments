package lab02;

import java.util.Scanner;

public class ShoppingBill {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter price: ");
int price = input.nextInt();
System.out.print("Enter quantity: ");
int quantity = input.nextInt();
int total = price * quantity;
if (total >= 5000) {
    System.out.println("Discount applicable");
} else {
    System.out.println("No discount");
}
System.out.println("Total bill = " + total);
    }
}
