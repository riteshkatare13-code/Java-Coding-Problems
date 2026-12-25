import java.util.Scanner;
class DemoClass2{
	<T> void genericPrint(T t){
		System.out.println(t);
	}
	public static void main(String args[]){
		DemoClass2 obj = new DemoClass2();
		obj.genericPrint(101);
		obj.genericPrint("Hi Dosto");
		obj.genericPrint(10.1);
	}
}