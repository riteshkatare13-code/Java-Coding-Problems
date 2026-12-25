import java.util.Scanner;

public class W02_P4{
	static class Rectangle{
		int length;
		int width;
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		Rectangle r = new Rectangle();
		r.length = s.nextInt();
		r.width = s.nextInt();
		int sum = (r.length + r.width);
		System.out.println("Sum of length and width is : "+sum);
	}
}