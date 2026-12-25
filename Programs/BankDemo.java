import java.io.*;
class InsufficientFundsException extends Exception{
	public double amount;
	public InsufficientFundsException(double amount){
		this.amount = amount;
	}
	public double getamount(){
		return amount;
	}
}
class CheckingAmount{
	public double balance;
	public String number;
	public CheckingAmount(String number){
		this.number = number;
	}
	public void deposit(double amount){
		balance = balance + amount;
	}
	public void withdraw(double amount) throws InsufficientFundsException{
		if(amount <= balance){
			balance = balance - amount;
		}
		else{
			double needs = amount - balance;
			throw new InsufficientFundsException(needs);
		}
	}
	public double getBalance(){
		return balance;
	}
	public String getNumber(){
		return number;
	}
}
public class BankDemo{
	public static void main(String args[]){
		CheckingAmount c = new CheckingAmount("ARN2346");
		System.out.println("Account No. is : " + c.getNumber());
		c.deposit(500);
		System.out.println("$500 deposited Successfully");
		try{
			System.out.println("\n Withdrawing $300");
			c.withdraw(300);
			System.out.println("\n Withdrawing $600");
			c.withdraw(600);
		}
		catch(InsufficientFundsException e){
			System.out.println("Sorry You are short by...! " +e.getamount());
			e.printStackTrace();
		}
	}
}