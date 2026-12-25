import java.util.Scanner;

public class W04_P3{
	static class Account{
		private int balance;
		public void getBalance(){
			System.out.println("Account Balance is : "+balance);
		}
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		Account a = new Account();
		a.balance = s.nextInt();
		a.getBalance();
	}
}