import java.lang.*;

class ThreadX implements Runnable{
	public void run(){
		for(int i=0;i<=5;i++){
			System.out.println("From Thread A with i = "+-1*i);
		}
		System.out.println("Exiting from Thread A... ");
	}
}
class ThreadY implements Runnable{
	public void run(){
		for(int j=0;j<=5;j++){
			System.out.println("From Thread B with j = "+2*j);
		}
		System.out.println("Exiting from Thread B... ");
	}
}
class ThreadZ implements Runnable{
	public void run(){
		for(int k=0;k<=5;k++){
			System.out.println("From Thread C with k = "+2*k+1);
		}
		System.out.println("Exiting from Thread C... ");
	}
}
class MultiThreadRunnable{
	public static void main(String args[]){
		ThreadX x = new ThreadX();
		Thread t1 = new Thread(x);
		ThreadY y = new ThreadY();
		Thread t2 = new Thread(y);
		ThreadZ z = new ThreadZ();
		Thread t3 = new Thread(z);
		t1.start();
		t2.start();
		t3.start();
		System.out.println("MultiThreading is Over...");
	}
}