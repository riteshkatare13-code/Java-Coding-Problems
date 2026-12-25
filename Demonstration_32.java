class Rectangle {
	double l,b;
	double h;
	
	double Perimeter(){
		return 2*(l+b);
	}
	double area() {
		return l*b;
	}
}

class Demonstration_32 {
	public static void main(String args[]) {
		Rectangle r = new Rectangle();
		r.l = 2.0;
		r.b = 6.0;
		r.h = 7.0;
		System.out.println("Perimeter of rectangle is :" + r.Perimeter());
		System.out.println("Area of rectangle is :" + r.area());
	}
}