import java.util.Scanner;

class Circle10{
	static double x,y,r;
	static double a,b;
	
	public boolean circleposition(){
		double x,y;
		double a,b;
		double dx = a-x;
		double dy = b-y;
		double distance = Math.sqrt((dx*dx)+(dy*dy));
		if(distance < r){
			System.out.println("Point is inside the circle");
		}else if(distance == r){
			System.out.println("Point is on the circle");
		}else{
			System.out.println("Point is outside the circle");
		}
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		Circle10 c = new Circle10();
		System.out.println("Enter x-coordinate of circle :");
		c.x = s.nextDouble();
		System.out.println("Enter y-coordinate of circle :");
		c.y = s.nextDouble();
		System.out.println("Enter radius of circle :");
		c.r = s.nextDouble();
		System.out.println("Enter a-coordinate of point :");
		c.a = s.nextDouble();
		System.out.println("Enter b-coordinate of point :");
		c.b = s.nextDouble();
	}
}