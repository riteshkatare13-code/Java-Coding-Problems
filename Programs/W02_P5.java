import java.util.Scanner;

public class W02_P5{
	static class Circle{
		int radius;
		
		Circle(int radius){
			this.radius = radius;
		}
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		int r = s.nextInt();
		Circle c = new Circle(r);
		System.out.println("Radius of Circle is : "+c.radius);
	}
}