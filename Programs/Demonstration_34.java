class Circle {
	double x,y;
	double r;
	
	double circumference(){
		return 2*3.14157*r;
	}
	double area() {
		return (22/7)*r*r;
	}
}
class Demonstration_34{
	public static void main(String args[]){
		Circle c1 = new Circle();
		Circle c2 = new Circle();
		c1.x = 2.0;
		c1.y = 3.0;
		c1.r = 5.0;
		c2.x = -7.0;
		c2.y = -8.0;
		c2.r = 10.0;
		System.out.println("Circumference of circle is :" + c1.circumference());
		System.out.println("Area of circle is :" + c1.area());
		System.out.println("Circumference of circle is :" + c2.circumference());
		System.out.println("Area of circle is :" + c2.area());
	}
}