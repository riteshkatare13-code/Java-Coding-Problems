class ThreadA extends Thread{
	public void run(){
		System.out.println("Starting ThreadA ...");
		for(int i=0;i<=4;i++){
			System.out.println("\t From ThreadA = "+(2*i));
		}
		System.out.println("Exting Thread A...");
	}
}
class ThreadB extends Thread{
	public void run(){
		System.out.println("Starting ThreadB ...");
		for(int j=0;j<=4;j++){
			System.out.println("\t From ThreadB = "+(j*j));
		}
		System.out.println("Exting Thread B...");
	}
}
class ThreadC extends Thread{
	public void run(){
		System.out.println("Starting ThreadC ...");
		for(int k=0;k<=4;k++){
			System.out.println("\t From ThreadC = "+(2*k+1));
		}
		System.out.println("Exting Thread C...");
	}
}
class PriorityDemo{
	public static void main(String args[]){
		ThreadA A = new ThreadA();
		ThreadB B = new ThreadB();
		ThreadC C = new ThreadC();
		C.setPriority(Thread.MAX_PRIORITY);
		B.setPriority(A.getPriority() + 1);
		A.setPriority(Thread.MIN_PRIORITY);
		System.out.println("Thread A Started...!");
		A.start();
		System.out.println("Thread B Started...!");
		B.start();
		System.out.println("Thread C Started...!");
		C.start();
		System.out.println("Exit from main Thread Execution");
	}
}
