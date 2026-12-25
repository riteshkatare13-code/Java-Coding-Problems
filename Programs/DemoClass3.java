import java.util.Scanner;
class DemoClass3{
	<T> void genericPrint(T t){
		System.out.println(t);
	}
	public static void main(String args[]){
	    Scanner s = new Scanner(System.in);
		DemoClass3 obj = new DemoClass3();
		System.out.print("Enter Input1 : ");
		int n = s.nextInt();
		s.nextLine();
		System.out.print("Enter Input2 : ");
		String m = s.nextLine();
		System.out.print("Enter Input3 : ");
		double p = s.nextDouble();
		obj.genericPrint(n);
		obj.genericPrint(m);
		obj.genericPrint(p);
	}
}