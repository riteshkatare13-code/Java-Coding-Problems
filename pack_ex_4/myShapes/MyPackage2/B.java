package MyPackage2;
import MyPackage1.*;

public class B{
	public B() {
		MyPackage1.X x = new MyPackage1.X();
		System.out.println("I am Constructor from class B of MyPackage2");
		//System.out.println("n from B of MyPackage2"+x.n);
		//System.out.println("p from B of MyPackage2"+x.p);
		//System.out.println("q from B of MyPackage2"+x.q);
		System.out.println("r from B of MyPackage2 = "+x.r);
	}
}