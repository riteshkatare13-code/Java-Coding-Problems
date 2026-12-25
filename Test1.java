public class Test1 implements Runnable{
	static void main(String args[]){
		Thread T1 = new Thread(new R(1));
		Thread T2 = new Thread(new R(2));
		T1.start();
		T2.start();
		try{
			T1.join();
			T2.join();
		}
		catch(InterruptedException e){
		}
		System.out.println("Done");
	}
}