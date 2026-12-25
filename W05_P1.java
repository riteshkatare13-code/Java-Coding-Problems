import java.util.Scanner;

interface Number{
	int findsqr(int i);
}
class A implements Number{
	int i, square;
	public int findsqr(int i){
		square = i*i;
		return square;
	}
}
public class W05_P1{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		int i = s.nextInt();
		A a = new A();
	    System.out.println(a.findsqr(i));
	}
}