package theory2;

import java.util.Scanner;
import java.util.Random;

public class Calculator {

static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {

  int choice;



  do {

     showMenu();

     System.out.print("Enter your choice: ");



     if (sc.hasNextInt()) {

         choice = sc.nextInt();

     } else {

         sc.next();     // throw away wrong input

         choice = -1;

     }



     switch (choice) {

         case 1:

           add();

           break;

         case 2:

           subtract();

           break;

         case 3:

           multiply();

           break;

case 4:

  divide();

  break;

case 5:

  sine();

  break;

case 6:

  cosine();

  break;

case 7:

  tangent();

  break;

case 8:

  power();

  break;

case 9:

  squareRoot();

  break;

case 10:

  naturalLog();

  break;

case 11:

  log10();

  break;

case 12:

  ceilNumber();

  break;

case 13:

  floorNumber();

  break;

case 14:

  roundNumber();

  break;

case 15:

  absolute();

  break;

case 16:

  minimum();

  break;

case 17:

  maximum();

  break;

case 18:

  randomNumber();

  break;

case 0:

  System.out.println("Calculator closed. Goodbye!");

  break;

default:

  System.out.println("Invalid choice! Please enter a number from 0 to 18.");

      }



    } while (choice != 0);

}






static void showMenu() {

    System.out.println("\n===== SCIENTIFIC CALCULATOR =====");

    System.out.println("1. Addition");

    System.out.println("2. Subtraction");

    System.out.println("3. Multiplication");

    System.out.println("4. Division");

    System.out.println("5. Sine (degrees)");

    System.out.println("6. Cosine (degrees)");

    System.out.println("7. Tangent (degrees)");

    System.out.println("8. Power");

    System.out.println("9. Square root");

    System.out.println("10. Natural log (ln)");

    System.out.println("11. Log base 10");

    System.out.println("12. Ceil");

    System.out.println("13. Floor");

    System.out.println("14. Round");

    System.out.println("15. Absolute value");

    System.out.println("16. Minimum");

    System.out.println("17. Maximum");

    System.out.println("18. Random number");

    System.out.println("0. Exit");

}






// keeps asking until the user types a proper number

static double getNumber(String message) {

    System.out.print(message);

    while (!sc.hasNextDouble()) {

        System.out.println("Invalid input! Please enter a number.");

        sc.next();

        System.out.print(message);

    }

    return sc.nextDouble();

}






static void add() {

    double a = getNumber("Enter first number: ");

    double b = getNumber("Enter second number: ");

    System.out.println("Result: " + (a + b));

}



static void subtract() {

    double a = getNumber("Enter first number: ");

    double b = getNumber("Enter second number: ");

    System.out.println("Result: " + (a - b));

}



static void multiply() {

    double a = getNumber("Enter first number: ");

    double b = getNumber("Enter second number: ");

    System.out.println("Result: " + (a * b));

}



static void divide() {

    double a = getNumber("Enter first number: ");

    double b = getNumber("Enter second number: ");



    if (b == 0) {

        System.out.println("Error: Cannot divide by zero!");

    } else {

        System.out.println("Result: " + (a / b));

    }

}






static void sine() {

    double angle = getNumber("Enter angle in degrees: ");

    double radians = Math.toRadians(angle);

    System.out.println("Result: " + Math.sin(radians));

}



static void cosine() {

    double angle = getNumber("Enter angle in degrees: ");

    double radians = Math.toRadians(angle);

    System.out.println("Result: " + Math.cos(radians));

}



static void tangent() {

    double angle = getNumber("Enter angle in degrees: ");

    double radians = Math.toRadians(angle);



    // tan is not defined when cos is 0 (90, 270 ...)

    if (Math.abs(Math.cos(radians)) < 0.0000001) {

        System.out.println("Error: Tangent is undefined for this angle!");

    } else {

        System.out.println("Result: " + Math.tan(radians));

    }

}






static void power() {

    double base = getNumber("Enter base: ");

    double exponent = getNumber("Enter exponent: ");

    double result = Math.pow(base, exponent);



    if (Double.isNaN(result) || Double.isInfinite(result)) {

        System.out.println("Error: This power cannot be calculated!");

    } else {

        System.out.println("Result: " + result);

    }

}



static void squareRoot() {

    double num = getNumber("Enter a number: ");



    if (num < 0) {

        System.out.println("Error: Cannot find square root of a negative number!");

    } else {

        System.out.println("Result: " + Math.sqrt(num));

    }

}



static void naturalLog() {

    double num = getNumber("Enter a number: ");



    if (num <= 0) {

        System.out.println("Error: Log is only defined for numbers greater than 0!");

    } else {

        System.out.println("Result: " + Math.log(num));

    }

}



static void log10() {

    double num = getNumber("Enter a number: ");



    if (num <= 0) {

        System.out.println("Error: Log is only defined for numbers greater than 0!");

    } else {

        System.out.println("Result: " + Math.log10(num));

    }

}






static void ceilNumber() {

    double num = getNumber("Enter a number: ");

    System.out.println("Result: " + Math.ceil(num));

}



static void floorNumber() {

    double num = getNumber("Enter a number: ");

    System.out.println("Result: " + Math.floor(num));

}

static void roundNumber() {

    double num = getNumber("Enter a number: ");

    System.out.println("Result: " + Math.round(num));

}






static void absolute() {

    double num = getNumber("Enter a number: ");

    System.out.println("Result: " + Math.abs(num));

}



static void minimum() {

    double a = getNumber("Enter first number: ");

    double b = getNumber("Enter second number: ");

    System.out.println("Result: " + Math.min(a, b));

}



static void maximum() {

    double a = getNumber("Enter first number: ");

    double b = getNumber("Enter second number: ");

    System.out.println("Result: " + Math.max(a, b));

}



static void randomNumber() {

    // random number between 0.0 and 1.0

        System.out.println("Random number: " + Math.random());

    }

}
