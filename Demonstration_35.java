class Circle {
	double x,y;
	double r;
	
	double circumference(){
		return 2*3.14*r;
	}
	double area(){
		return (22/7)*r*r;
	}
}
class Box {
	double height;
	double width;
	double depth;
	double a;
	double area(){
		a = (width*height + height*depth + width*depth);
		return a;
	}
	double volume(){
		double v;
		v = width*height*depth;
		return v;
	}
}
class Demonstration_35 {
	public static void main(String args[]){
		Circle c = new Circle();
		Box b = new Box();
		c.x = 2.0;
		c.y = 3.0;
		c.r = 4.0;
		b.height = 5.0;
		b.width = 6.0;
		b.depth = 7.0;
		System.out.println("Circumference of circle is :" + c.circumference());
		System.out.println("Area of circle is :" + c.area());
		System.out.println("Area of Box is :" + b.area());
		System.out.println("Volume of Box is :" + b.volume());
	}
}