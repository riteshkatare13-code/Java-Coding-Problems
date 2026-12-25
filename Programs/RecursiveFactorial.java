import java.util.Scanner;

public class RecursiveFactorial{
	int p;
	int factorial(int p) {
		if (p==0){
			return(1);
		}else{
			return(p*factorial(p-1));
		}
	}
    public static void main(String args[]){
		RecursiveFactorial x = new RecursiveFactorial();
	    Scanner s = new Scanner(System.in);
	    System.out.print("Enter The Number : ");
	    x.p = s.nextInt();
	    System.out.println("Enter The Number : ");
	    System.out.println("Factorial of "+ x.p+": "+ x.factorial(x.p));
	}
}
