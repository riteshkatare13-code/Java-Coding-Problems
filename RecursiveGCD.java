import java.util.Scanner;

public class RecursiveGCD {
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
	public static void main(String args[]) {
		RecursiveGCD g = new RecursiveGCD();
		Scanner s = new Scanner(System.in);
		System.out.print("Enter Number 1 :");
		g.m = s.nextInt();
		System.out.print("Enter Number 2 :");
		g.n = s.nextInt();
		System.out.println("GCD OF GIVEN NUMBERS IS :" + g.gcd(g.m,g.n));
	}
}
		
		