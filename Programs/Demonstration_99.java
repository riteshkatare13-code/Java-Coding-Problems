class A {
	protected int j = 1000;
	void print() {
		System.out.println("I am from A "+ j);
	}
}
interface C {
	public static int i = 555;
	void printInterfaceC();
}
interface D {
	public static int k = 666;
	void printInterfaceD();
}
class B extends A implements C, D{
	public int aValue = 999;
	public void printInterfaceC(){
		System.out.println("I am from C "+ i);
	}
	public void printInterfaceD(){
		System.out.println("I am from D "+ k);
	}
	public void printB(){
		super.print();
	}
		
}
public class Demonstration_99{
	public static void main(String args[]){
		B b = new B();
		b.printB();
		b.printInterfaceC();
		b.printInterfaceD();
		System.out.println("I am from B "+b.aValue);
	}
}