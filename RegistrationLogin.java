package theory2;

import java.util.Scanner;

public class RegistrationLogin {

  static Scanner sc = new Scanner(System.in);

  // arrays to store info of 3 users only

  static String[] fullNames = new String[3];

  static String[] usernames = new String[3];

  static String[] emails = new String[3];

  static String[] passwords = new String[3];

  static int userCount = 0;



  public static void main(String[] args) {

    int choice;

    do {

      showMenu();

      System.out.print("Enter your choice: ");

      String line = sc.nextLine().trim();



      if (line.equals("1")) {

           registerUser();

      } else if (line.equals("2")) {

           loginUser();

      } else if (line.equals("3")) {

           System.out.println("Program ended. Goodbye!");

      } else {

           System.out.println("Invalid choice. Please enter 1, 2 or 3.");

      }



      // choice only used to stop the loop

      if (line.equals("3")) {

           choice = 3;

      } else {

           choice = 0;

      }



    } while (choice != 3);

}

static void showMenu() {

    System.out.println("\n===== USER SYSTEM =====");

    System.out.println("1. Register");

    System.out.println("2. Login");

    System.out.println("3. Exit");

}






static void registerUser() {

    if (userCount == 3) {

        System.out.println("Registration failed: only 3 users can be stored.");

        return;

    }



    System.out.print("Enter full name: ");

    String name = sc.nextLine();

    System.out.print("Enter username: ");

    String username = sc.nextLine();

    System.out.print("Enter email: ");

    String email = sc.nextLine();

    System.out.print("Enter password: ");

    String password = sc.nextLine();



    // 1. empty fields

    if (name.trim().isEmpty() || username.isEmpty()

          || email.trim().isEmpty() || password.isEmpty()) {

        System.out.println("Error: No field can be left empty.");

        return;

    }



    // 2. username rules

    if (!checkUsername(username)) {

        System.out.println("Error: Username must have at least 5 characters and no spaces.");

        return;

    }



    // 3. email rules

    if (!checkEmail(email)) {

        System.out.println("Error: Email must contain @ and a period (.) after @.");

        return;

    }



    // 4. password rules

    if (!checkPassword(password)) {

        System.out.println("Error: Password must be at least 8 characters and contain");

       System.out.println("     an uppercase letter, a lowercase letter, a digit and a special character.");

        return;

    }

    // 5. duplicate username

    if (usernameExists(username)) {

        System.out.println("Error: This username is already registered. Try another one.");

        return;

    }



    // everything is fine, save the user

    fullNames[userCount] = name.trim();

    usernames[userCount] = username;

    emails[userCount] = email.trim();

    passwords[userCount] = password;

    userCount++;



    System.out.println("Registration successful! You can now login.");

}



static boolean checkUsername(String username) {

    if (username.length() < 5) {

        return false;

    }

    if (username.contains(" ")) {

        return false;

    }

    return true;

}



static boolean checkEmail(String email) {

    if (email.contains(" ")) {

        return false;

    }

    int atPos = email.indexOf('@');

    if (atPos <= 0) {            // no @ or @ at the start

        return false;

    }

    int dotPos = email.indexOf('.', atPos + 1);

    if (dotPos == -1) {          // no dot after @

        return false;

    }

    if (dotPos == atPos + 1) {       // dot right after @ (like a@.com)

        return false;

    }

    if (dotPos == email.length() - 1) { // nothing after dot

        return false;

    }

    return true;

}



static boolean checkPassword(String password) {

    if (password.length() < 8) {

        return false;

    }



    boolean hasUpper = false;

    boolean hasLower = false;

    boolean hasDigit = false;

    boolean hasSpecial = false;



    for (int i = 0; i < password.length(); i++) {

        char ch = password.charAt(i);



        if (Character.isUpperCase(ch)) {

            hasUpper = true;

        } else if (Character.isLowerCase(ch)) {

            hasLower = true;

        } else if (Character.isDigit(ch)) {

            hasDigit = true;

        } else {

            hasSpecial = true;

        }

    }



    return hasUpper && hasLower && hasDigit && hasSpecial;

}

static boolean usernameExists(String username) {

    for (int i = 0; i < userCount; i++) {

        if (usernames[i].equals(username)) {

            return true;

        }

    }

    return false;

}






static void loginUser() {

    if (userCount == 0) {

        System.out.println("No user is registered yet. Please register first.");

        return;

    }



    String again;

    do {

        System.out.print("Enter username: ");

        String username = sc.nextLine();

        System.out.print("Enter password: ");

        String password = sc.nextLine();



        boolean found = false;

          for (int i = 0; i < userCount; i++) {

              if (usernames[i].equals(username) && passwords[i].equals(password)) {

                  System.out.println("Login successful! Welcome, " + fullNames[i] + ".");

                  found = true;

                  break;

              }

          }



          if (found) {

              return;

          }



          System.out.println("Login failed: invalid username or password.");

          System.out.print("Do you want to try again? (y/n): ");

          again = sc.nextLine().trim();



        } while (again.equalsIgnoreCase("y"));

    }

}
