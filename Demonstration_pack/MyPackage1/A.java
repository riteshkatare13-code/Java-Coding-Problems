package MyPackage1;
import MyPackage1.X;

public class A{
	public A(){
		X x = new X();
		System.out.println("I am constructor from class A");
		System.out.println("n from X = "+x.n);
		//System.out.println("p from X = "+x.p);
		//System.out.println("q from X = "+x.q);
		System.out.println("r from X = "+x.r);
	}
}