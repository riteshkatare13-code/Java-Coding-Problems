import java.util.Scanner;

public class Factorial_Cal{
	int p;
	int factorial(int p) {
		if (p==0){
			return(1);
		}else{
			return(p*factorial(p-1));
		}
	}
    public static void main(String args[]){
		Factorial_Cal x = new Factorial_Cal();
	    Scanner s = new Scanner(System.in);
	    System.out.print("Enter The Number : ");
	    x.p = s.nextInt();
	    System.out.println("Factorial of "+ x.p+": "+ x.factorial(x.p));
	}
}
