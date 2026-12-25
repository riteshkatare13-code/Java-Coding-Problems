class Animal{
	String color = "White";
	void eat(){
		System.out.println("Eating Food...");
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
	void working(){
		super.eat();
		eat();
		bark();
	}
	void printcolor(){
		System.out.println(color);
		System.out.println(super.color);
	}
}
class TestSuper1.O{
	public static void main(String args[]){
		Dog d = new Dog();
		d.printcolor();
		d.working();
	}
}