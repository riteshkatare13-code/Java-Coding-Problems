class Circle {
	double x,y;
	double r;
	
	double circumference() {
		return 2*(22/7)*r;
	}
	double area() {
		return (22/7)*r*r;
	}
}
class Demonstration_31 {
	public static void main(String args[]) {
		Circle c = new Circle();
		c.x = 0.0;
		c.y = 0.0;
		c.r = 5.0;
		System.out.println("Circumference of circle is :" + c.circumference());
		System.out.println("Area of circle is :" + c.area());
	}
}
		
	