package MyPackage2;
import MyPackage1.*;

public class Z extends MyPackage1.X {
	public Z(){
		System.out.println("I am Constructor from class Z:");
		//System.out.println("n from Z = "+n);
		//System.out.println("p from Z"+p);
		System.out.println("q from Z = "+q);
		System.out.println("r from Z = "+r);
	}
}