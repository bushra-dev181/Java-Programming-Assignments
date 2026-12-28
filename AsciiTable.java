package loops;


public class AsciiTable {
public static void main(String[] args) {

        int count = 0;

        for (char ch = '!'; ch <= '~'; ch++) {

            System.out.print(ch + " ");

            count++;

            if (count % 10 == 0) {

                System.out.println();

            }

        }

    }
}
