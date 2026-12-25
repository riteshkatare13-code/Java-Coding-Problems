class Account{
	public int balance;
	public int accountNo;
	
	public Account(int accountNo, int balance){
		this.accountNo = accountNo;
		this.balance = balance;
	}
	
	void displayBalance(){
		System.out.println("Account No. is : "+ accountNo);
		System.out.println(" Balance : "+ balance);
	}
	synchronized void deposite(int amount){
		balance = balance + amount;
		System.out.println(amount + " is deposited : ");
		displayBalance();
	}
	synchronized void Withdraw(int amount){
		balance = balance - amount;
		System.out.println(amount + " is withdrawn : ");
		displayBalance();
	}
	
}
class Transactiondeposite implements Runnable{
	Account accountX;
	int amount;
	Transactiondeposite(Account x, int amount){
		accountX = x;
		this.amount = amount;
		new Thread(this).start();
	}
	public void run(){
		accountX.deposite(amount);
	}
}
class TransactionWithdraw implements Runnable{
	Account accountY;
	int amount;
	TransactionWithdraw(Account y, int amount){
		accountY = y;
		this.amount = amount;
		new Thread(this).start();
	}
	public void run(){
		accountY.Withdraw(amount);
	}
}
class Transaction{
	public static void main(String args[]){
		Account ABC = new Account(854, 9000);
		Transactiondeposite t1 = new Transactiondeposite(ABC, 500);
		TransactionWithdraw t2 = new TransactionWithdraw(ABC, 900);
		System.out.println("Final Balance is :"+ ABC.balance);
	}
}