package conditions;

import java.util.Random;

public class RandomPhoneNumber {
public static void main(String[] args) {

    Random random = new Random();

    int first = random.nextInt(8) * 100

           + random.nextInt(8) * 10

           + random.nextInt(8);

    int second = random.nextInt(743);

    int third = random.nextInt(10000);

    System.out.printf("%03d-%03d-%04d", first, second, third);

    }
}
