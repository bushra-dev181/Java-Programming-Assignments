package labmid;

import java.util.Scanner;

public class SecurityCode {
public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter Registration Number: ");
     String reg = sc.nextLine();
     int sum = 0;
     System.out.print("Modified Digits: ");
     for (int i = 0; i < reg.length(); i++) {
        char ch = reg.charAt(i);
        if (ch >= '0' && ch <= '9') {
            int digit = ch - '0';
            if (digit == 2 || digit == 3 ||
                digit == 5 || digit == 7) {
                digit = digit * 3;

                                                                                    

             }
             else if (digit % 2 == 0) {
                digit = digit + 5;
             }
             else {
                digit = digit - 1;
             }
             System.out.print(digit + " ");
             sum = sum + digit;
          }
        }
        System.out.println();
        System.out.println("Total Sum: " + sum);

        if (sum > 50) {
            System.out.println("it has High Security");
        }
        else if (sum >= 30) {
            System.out.println(" it has Medium Security");
        }
        else {
            System.out.println("it has Basic Security");
        }
        sc.close();
    }
}
