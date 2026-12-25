import java.util.Scanner;

class Circle10{
	double x, y, r;
	
	public Circle10(double x, double y, double r){
		this.x = x;
		this.y = y;
		this.r = r;
	}
	
	public void circleposition(double a, double b){
		double dx = a - this.x;
		double dy = b - this.y;
		double distance = Math.sqrt((dx*dx)+(dy*dy));
		if(distance < this.r){
			System.out.println("Point is inside the circle");
		}else if(distance == this.r){
			System.out.println("Point is on the circle");
		}else{
			System.out.println("Point is outside the circle");
		}
	}
}
class Demonstration100{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
	
	    System.out.print("Enter x-coordinate of circle :- ");
	    double CircleX = s.nextDouble();
	    System.out.print("Enter y-coordinate of circle :- ");
	    double CircleY = s.nextDouble();
	    System.out.print("Enter radius of circle :- ");
	    double CircleR = s.nextDouble();
	
	    Circle10 c = new Circle10(CircleX, CircleY, CircleR);
	
	    System.out.print("Enter x-coordinate of point :- ");
	    double PointA = s.nextDouble();
	    System.out.print("Enter y-coordinate of point :- ");
	    double PointB = s.nextDouble();
	    c.circleposition(PointA, PointB);
	}
}