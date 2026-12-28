package conditions;

import java.util.Scanner;

public class MarksGrade {
public static void main(String[] args)

 { //intilizing the variable

   int marks;

   //applying the scanner library

   Scanner input= new Scanner (System.in);

   //taking m,arks from user

    System.out.println("enter your marks");

    marks= input.nextInt();

    //using conditional system checking the student grades according to there marks

    if(marks>90)

    {

        System.out.println("A");

    }

    else if(marks>80)

    {

        System.out.println("B");

    }

    else if(marks>70)

    {

        System.out.println("C");

    }

    else if(marks>60)

    {

        System.out.println("D");

    }

    else

    {

        System.out.println("F");

    }

}
}
