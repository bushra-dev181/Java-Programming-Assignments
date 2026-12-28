package loops;

import java.util.Scanner;

public class HcfLcm {
public static void main(String[] args) {

 Scanner sc = new Scanner(System.in);

  System.out.print("Enter how many numbers: ");

        int n = sc.nextInt();

        System.out.print("Enter number 1: ");

        int a = sc.nextInt();

        int hcf = a;

        int lcm = a;

        for (int i = 2; i <= n; i++) {

            System.out.print("Enter number " + i + ": ");

            int b = sc.nextInt();

            int x = hcf;

            int y = b;

            while (y != 0) {

                int r = x % y;

                x = y;

                y = r;

            }

            hcf = x;

            lcm = (lcm / x) * b;

        }

        System.out.println("HCF = " + hcf);

        System.out.println("LCM = " + lcm);

        sc.close();

    }
}
