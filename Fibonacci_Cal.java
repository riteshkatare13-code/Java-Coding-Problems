import java.util.Scanner;

public class Fibonacci_Cal{
	static int fibonnaci(int n){
		if(n == 0){
			return 0;
		}else if(n == 1){
			return 1;
		}else{
			return fibonnaci(n - 1) + fibonnaci(n - 2);
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number :- ");
		int n = sc.nextInt();
		System.out.println("Fibonacci Value for Give Range of Input : - " + fibonnaci(n));
	}
}