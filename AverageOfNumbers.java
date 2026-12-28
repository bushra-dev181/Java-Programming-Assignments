package loops;


public class AverageOfNumbers {
public static void main(String[] args) {

       int c = 1;

int sum = 0;

 while (c <= 10) {

    sum = sum + c; // Adds numbers 1 + 2 + 3 + ... + 10

    c = c + 1;     // Increments counter

}

 double Avg = sum / 10.0;

System.out.println("Avg is " + Avg);

}
}
