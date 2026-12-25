import java.util.Scanner;

public class RecursiveFactorial2{
	int p;
	int q;
	int factorial(int p) {
		if (p==0){
			return(1);
		}else{
			return(p*factorial(p-1));
		}
	}
	int fact(int q){
	    if(q == 0){
		    return 0;
		}else{
		    return (q+fact(q-1));
		}
	}
    public static void main(String args[]){
		RecursiveFactorial2 x = new RecursiveFactorial2();
	    Scanner s = new Scanner(System.in);
	    System.out.print("Enter The Input 1 : ");
	    x.p = s.nextInt();
	    System.out.println("Factorial of "+ x.p+": "+ x.factorial(x.p));
		s.nextLine();
		System.out.println("Enter The Input 2 : ");
		x.q = s.nextInt();
		System.out.println("Sum of given factorial series : "+ x.fact(x.q));
	}
}