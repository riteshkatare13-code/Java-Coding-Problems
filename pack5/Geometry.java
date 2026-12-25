import myInterface.*;

import java.util.Scanner;

class Geometry{
	static void display(double x, double y){
		System.out.println("Area = " + x + ", Perimeter = " + y);
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		Circle c = new Circle();
		System.out.print("Enter the value of Radius :");
		c.radius = s.nextDouble();
		Rectangle r = new Rectangle();
		System.out.print("Enter the length of rectangle :");
		r.length = s.nextDouble();
		System.out.print("Enter the width of rectangle :");
		r.width = s.nextDouble();
		Ellipse e = new Ellipse();
		System.out.print("Enter the MinorAxis of Ellipse :");
		e.minor = s.nextDouble();
		System.out.print("Enter the MajorAxis of Ellipse :");
		e.major = s.nextDouble();
		GeoAnalyzer geoItem;
		geoItem = c;
		display(geoItem.area(), geoItem.perimeter());
		geoItem = r;
		display(geoItem.area(), geoItem.perimeter());
		geoItem = e;
		display(geoItem.area(), geoItem.perimeter());
	}
}