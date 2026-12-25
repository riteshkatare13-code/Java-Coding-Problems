class Bike{
	void run(){
		System.out.println("Running");
	}
}
class splendor extends Bike{
	void run(){
		System.out.println("Running at 60kmph");
	}
}
class Dynamic_method_dispatch{
	public static void main(String args[]){
		splendor s = new splendor();
		s.run();
		Bike B = new Bike();
		B.run();
		Bike b = new splendor();
		b.run();
	}
}
		