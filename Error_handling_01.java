import java.util.Scanner;
import java.util.InputMismatchException;


class Error_handling_01{
	public static void main(String args[]){
		try{
			Scanner s = new Scanner(System.in);
		    System.out.print("Enter value of a :");
		    int a = s.nextInt();
		    System.out.print("Enter value of b :");
		    int b = s.nextInt();
		    int c = a/b;
			System.out.println("Value of C : "+c);
		}
		catch(InputMismatchException e){
			System.out.println("Invalid Input...! Enter an integer value ");
		}
		catch(ArithmeticException e){
			System.out.println("Divide by zero error...");
		}
	}
}