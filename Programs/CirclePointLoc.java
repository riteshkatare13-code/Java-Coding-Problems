import java.util.Scanner;

class CirclePointLoc{
	static double x, y, r;
	public static class Point{
		double a, b;
	}
    public void PointLoc(Point p){
        double dx = p.a - x;
        double dy = p.b - y;
        double distance = Math.sqrt((dx*dx) + (dy*dy));
        if(distance < r){
            System.out.println("Point is Inside The Circle");
		}else if(distance == r){
			System.out.println("Point is On The Circle");
		}else{
			System.out.println("Point is Outside The Circle");
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		CirclePointLoc c = new CirclePointLoc();
		System.out.print("Enter Radius Of Circle : ");
		c.r = sc.nextDouble();
		System.out.print("Enter Co-ordinates Of Circle (x,y) : ");
		c.x = sc.nextDouble();
		c.y = sc.nextDouble();
		Point pa = new Point();
		System.out.print("Enter Co-ordinates Of Point (a,b) : ");
		pa.a = sc.nextDouble();
		pa.b = sc.nextDouble();
		c.PointLoc(pa);
	}
}