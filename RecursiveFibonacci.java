import java.util.Scanner;

class RecursiveFibonacci {
	int n;
	int fibonacci(int n){
		if (n==0){
			return 0;
		}else if (n==1){
			return 1;
		}else{
			return (fibonacci(n-1)+fibonacci(n-2));
		}
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the Number :");
		RecursiveFibonacci x = new RecursiveFibonacci();
		x.n = s.nextInt();
		for(int i=0;i<x.n;i++)
		System.out.println("Fibonacci of " + x.n + " is :" + x.fibonacci(i));
	}
}