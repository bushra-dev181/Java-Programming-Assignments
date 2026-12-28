package conditions;

import java.util.Scanner;

public class DepartmentOffer {
    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.println("enter your percentage");
int marks = input.nextInt();
if (marks >= 85) {
    System.out.println("CS");
} else if (marks >= 75) {
    System.out.println("CE");
} else {
    System.out.println("Civil engineering");
}
    }
}
