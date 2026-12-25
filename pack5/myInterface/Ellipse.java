package myInterface;

class Ellipse implements GeoAnalyzer{
	double minor;
	double major;
	public double area(){
		return PI*minor*major;
	}
	public double perimeter(){
		return PI*(minor+major);
	}
}