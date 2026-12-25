import java.util.*;

public class PrimeCheck{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : -- ");
		int n = sc.nextInt();
		boolean isPrime = true;
		
		if(n < 2){
			isPrime = false;
		}else{
			for(int i = 2; i * i <= n; i++){
				if(n % i == 0){
					isPrime = false;
					break;
				}
			}
		}
		if(isPrime){
			System.out.println("Given Number is Prime");
		}else{
			System.out.println("Given Number is NOT Prime");
		}
	}
}