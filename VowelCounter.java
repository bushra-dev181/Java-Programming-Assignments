package functions;

import java.util.Scanner;

public class VowelCounter {
static int countVowels(String str) {
    int count = 0;
    for (char ch : str.toLowerCase().toCharArray()) {
        if ("aeiou".indexOf(ch) >= 0) {
            count++;
        }
    }
    return count;
}

    public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Enter a string: ");
System.out.println("Number of Vowels in the string: " + countVowels(input.nextLine()));
    }
}
