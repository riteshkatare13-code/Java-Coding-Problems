class Animal{
	String color = "White";
	void eat(){
		System.out.println("Eating Food...");
	}
	void Anime(){
		System.out.println("Animal IS Created");
	}
}
class Dog extends Animal{
	String color = "Black";
	void eat(){
		System.out.println("Eating...");
	}
	void bark(){
		System.out.println("Barking...");
	}
	void Dogie(){
		System.out.println("Dog IS Created");
	}
	void working(){
		super.eat();
		eat();
		bark();
		super.Anime();
		Dogie();
	}
	void printcolor(){
		System.out.println(color);
		System.out.println(super.color);
	}
}
class TestSuper111{
	public static void main(String args[]){
		Dog d = new Dog();
		d.printcolor();
		d.working();
	}
}