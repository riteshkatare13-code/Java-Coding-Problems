abstract class Bike{
	abstract void run();
}
class Honda extends Bike{
	void run(){
		System.out.println("Running Safely");
	}
}
class Abstr{
	public static void main(String args[]){
		Bike obj = new Honda();
		obj.run();
	}
}