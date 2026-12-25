import java.util.Scanner;

public class W06_P3{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		try{
		    System.out.println("Division Successful...!");
			System.out.println("Result is : "+a/b);
		}
		catch(ArithmeticException e){
			System.out.println("Cannot Divide By Zero");
		}
		catch(Exception e){
		    System.out.println(e.getMessage());
		}
		
	}
}