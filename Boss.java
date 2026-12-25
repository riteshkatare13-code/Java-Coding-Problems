import java.util.Scanner;

class RecursiveFactorial {
	int p;
	int factorial(int p) {
		if (p==0){
			return(1);
		}else{
			return(p*factorial(p-1));
		}
	}
}
class RecursiveFibonacci extends RecursiveFactorial {
    int q;
	int fibonacci(int q){
		if (q==0){
			return 0;
		}else if (q==1){
			return 1;
		}else{
			return (fibonacci(q-1)+fibonacci(q-2));
		}
	}
}
class RecursiveGCD extends RecursiveFibonacci{
int m,n;
	int gcd(int m, int n){
		if (m>n){
			return gcd(n,m);
		}if (m==n){
			return m;
		}if (m==0){
			return n;
		}if (m==1){
			return 1;
		}else{
			return gcd(m,n%m);
		}
	}
}
class Boss{
	public static void main(String args[]) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the Number :");
		RecursiveGCD x = new RecursiveGCD();
		x.p = s.nextInt();
		System.out.println("Factorial of "+ x.p+": "+ x.factorial(x.p));
		x.q = s.nextInt();
		for(int i=0;i<x.q;i++)
		System.out.println("Fibonacci of " + x.q + " is :" + x.fibonacci(i));
	    System.out.print("Enter Number 1 :");
		x.m = s.nextInt();
		System.out.print("Enter Number 2 :");
		x.n = s.nextInt();
		System.out.println("GCD OF GIVEN NUMBERS IS :" + x.gcd(x.m,x.n));
	
	}
}