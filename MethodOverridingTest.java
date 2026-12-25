class Point2D{
	double x;
	double y;
	Point2D(double a, double b){
		x=a;
		y=b;
	}
	void display(){
		System.out.println("x = "+ x + ",y = "+y);
	}
}
class Point3D extends Point2D{
	double z;
	Point3D(double a, double b, double c){
		a=x;
		b=y;
		c=z;
	}
	void display(){
		System.out.println("x = "+ x + ",y = "+ y + ",z = "+z);
	}
}
class MethodOverridingTest{
	public static void main(String args[]){
		Point2D p = new Point2D(3.0, -4.0);
		p.display();
		Point3D q = new Point3D(4.0, 5.0, 6.0);
		q.display();
		Point2D x = (Point2D) q;
		x.display();
	}
}