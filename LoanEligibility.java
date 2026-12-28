package conditions;

import java.util.Scanner;

public class LoanEligibility {
public static void main(String[] args) {

     int salary;

     int yearjob;

     Scanner input= new Scanner(System.in);

     System.out.println("enter your salary");

     salary=input.nextInt();

     System.out.println("enter your years of jobs");

     yearjob=input.nextInt();

     if(salary>=30000)

     {

         if(yearjob>=2){

           System.out.println("you are qualify for the loan");}

        else{

           System.out.println("you must have been on your current job for at least two years to qualify");}

    }

    else

    {

         System.out.println("you must earn $30000 per year to qualify");

    }

}
}
