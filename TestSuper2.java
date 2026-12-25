class Animal{
	void eat(){
		System.out.println("Eating Food...");
	}
}
class Dog extends Animal{
	void eat(){
		System.out.println("EATING...");
	}
	void haramkhor(){
		System.out.println("Kutte Haramkhor Hote Hai...");
	}
	void work(){
		super.eat();
		haramkhor();
		eat();
	}
}
class TestSuper2{
	public static void main(String args[]){
		Dog g = new Dog();
		g.work();
	}
}
		
	