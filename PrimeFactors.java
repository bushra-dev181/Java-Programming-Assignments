package loops;

import java.util.Scanner;

public class PrimeFactors {
public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");

        int n = sc.nextInt();

        int i = 2;

        while (n > 1) {

            if (n % i == 0) {

                System.out.print(i);

                n = n / i;

                if (n > 1) {

                    System.out.print(", ");

                }

            } else {

                i++;

            }

        }

        sc.close();

    }
}
