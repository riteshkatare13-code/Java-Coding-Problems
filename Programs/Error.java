import java.util.Scanner;

class Error{
	public static void main(String args[]){
		try{
			Scanner s = new Scanner(System.in);
		    System.out.print("Enter value of a :");
		    int a = s.nextInt();
		    System.out.print("Enter value of b :");
		    int b = s.nextInt();
		    int c = a/b;
		}
		catch(InputMismatchException e){
			System.out.println("Invalid Input...!");
		}
		System.out.println("Value of C : "+c);
	}
}