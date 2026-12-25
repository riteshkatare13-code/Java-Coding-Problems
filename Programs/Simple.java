class A{
	private A(){
		//private constructor
	}
	void msg(){
		System.out.println("Class A : Hello JAVA!");
	}
}
public class Simple{
	public static void main(String args[]){
		A obj = new A();
	}
}