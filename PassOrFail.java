package conditions;

import java.util.Scanner;

public class PassOrFail {
public static void main(String[] args)

  {

      //initializing the variable

      int marks;

      //applying the scanner library

      Scanner input= new Scanner (System.in);

      //taking marks from user

      System.out.println("enter your marks");

      marks= input.nextInt();

      //using conditional system checking the student is pass or fail

      if(marks>=50)

      {

          System.out.println("CONGRAJULATION!you are pass");

      }

      else

      {

          System.out.println("sorry! you are fail");

      }
}
}
