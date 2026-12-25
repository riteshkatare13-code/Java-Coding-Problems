class Square {
	double a;
	
	double perimeter() {
		return 4*a;
	}
	double area() {
		return a*a;
	}
}

class Demonstration_33 {
	public static void main(String args[]) {
		Square s = new Square();
		s.a = 9.0;
		System.out.println("Perimeter of square is :" + s.perimeter());
		System.out.println("Area of square is :" + s.area());
	}
}