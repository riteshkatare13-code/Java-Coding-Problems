import java.util.Scanner;

public class GCD_Cal{
	static int gcd(int m, int n){
		if(m > n){
			return gcd(n,m);
		}else if(m == 0){
			return n;
		}else if(m == 1){
			return 1;
		}else if(m == n){
			return m;
		}else{
			return gcd(m, n%m);
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number1 :- ");
		int m = sc.nextInt();
		System.out.print("Enter Number2 :- ");
		int n = sc.nextInt();
		System.out.println("GCD Value for Give Input : - " + gcd(m,n));
	}
}