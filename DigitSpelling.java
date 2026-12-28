package conditions;

import java.util.Scanner;

public class DigitSpelling {
public static void main(String[] args)

 { //intilizing the variable

    int digit;

    //applying the scanner library

    Scanner input= new Scanner (System.in);

    //taking m,arks from user

    System.out.println("enter a digit");

    digit= input.nextInt();

    //using conditional system checking the student grades according to there marks

    if(digit==0){

      System.out.println("zero");}

    else if(digit==1){

      System.out.println("one");}

    else if(digit==2){

      System.out.println("two");}

    else if(digit==3){

      System.out.println("Three");}

    else if(digit==4){

      System.out.println("four");}

    else if(digit==5){

      System.out.println("five");}

    else if(digit==6){

      System.out.println("six");}

    else if(digit ==7){

      System.out.println("seven");}

    else if(digit==8){

      System.out.println("eight");}

    else if(digit==9){

     System.out.println("nine");}

    else{

      System.out.println("invalid input");}

}
}
