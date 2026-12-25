import java.util.Scanner;  // Import the Scanner class

class Maths {
  public static void main(String[] args) {  
    Scanner myObj = new Scanner(System.in);  // Create a Scanner object
    System.out.println("Enter value of a: ");
	int a = myObj.nextInt();
	System.out.println("Enter value of b: ");
	int b = myObj.nextInt();

    int sum = a+b;  // Read user input
	int sbtract = a-b;
	int mul = a*b;
	int div = a/b;
    System.out.println("Sum is: " + sum);	// Output user input
	System.out.println("-----------------------------");
	System.out.println("Subtraction is: " + sbtract);
	System.out.println("-----------------------------");
	System.out.println("Multiplicatin is: " + mul);
	System.out.println("-----------------------------");
	System.out.println("Division is: " + div);
  }
}