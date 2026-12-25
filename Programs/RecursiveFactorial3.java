import java.util.Scanner;

public class RecursiveFactorial3{
	int p;
	int factorial(int p){
		try{
			if (p==0){
				return(0);
			}else{
				return(p/factorial(p-1));
			}
		}catch(ArithmeticException e){
			System.out.println("Divide by zero ka lafda ho gaya");
		}
	}
	public static void main(String args[]){
		RecursiveFactorial3 x = new RecursiveFactorial3();
	    Scanner s = new Scanner(System.in);
	    System.out.print("Enter The Input  : ");
	    x.p = s.nextInt();
	    System.out.println("Subtraction of Factorial result "+": "+ x.factorial(x.p));
	}
}