package MyPackage;

public class MyClass{
	public void test(){
		System.out.println("Welcome to My Class");
	}
}
class PackageTestAppln{
	public static void main(String args[]){
		MyClass m = new MyClass();
		m.test();
	}
}