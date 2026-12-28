package loops;


public class StarPatterns {
public static void main(String[] args) {
int rows = 10;

// Pattern 1: Left-aligned increasing
 System.out.println("Pattern 1:");
for (int i = 1; i <= rows; i++) {
for (int j = 1; j <= i; j++) {
System.out.print("*");
}
System.out.println();
}
System.out.println();

// Pattern 2: Left-aligned decreasing
 System.out.println("Pattern 2:");
for (int i = rows; i >= 1; i--) {
for (int j = 1; j <= i; j++) {
System.out.print("*");
}
System.out.println();
}
System.out.println();

// Pattern 3: Right-aligned decreasing
 System.out.println("Pattern 3:");
for (int i = 0; i < rows; i++) {

// Print leading spaces
 for (int j = 0; j < i; j++) {
System.out.print(" ");
}

// Print stars
 for (int k = 0; k < rows - i; k++) {
System.out.print("*");
}
System.out.println();
}
System.out.println();

// Pattern 4: Right-aligned increasing
 System.out.println("Pattern 4:");
for (int i = 1; i <= rows; i++) {

// Print leading spaces
 for (int j = 1; j <= rows - i; j++) {
System.out.print(" ");
}

// Print stars
 for (int k = 1; k <= i; k++) {
System.out.print("*");
}
System.out.println();
}
}
}
