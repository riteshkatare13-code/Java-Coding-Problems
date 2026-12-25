class Circle {
	double x,y;
	double r;
	
	double circumference(){
		return 2*3.14157*r;
	}
	double area() {
		return (22/7)*r*r;
	}
	Circle(double a,double b,double c){
		x = a;
		y = b;
		r = c;
	}
}
class Demonstration_37{
	public static void main(String args[]){
		Circle c1 = new Circle(3.0,4.0,5.0);
		Circle c2 = new Circle(6.0,7.0,8.0);
		System.out.println("Circumference of circle is :" + c1.circumference());
		System.out.println("Area of circle is :" + c1.area());
		System.out.println("Circumference of circle is :" + c2.circumference());
		System.out.println("Area of circle is :" + c2.area());
	}
}