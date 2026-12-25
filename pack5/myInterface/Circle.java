package myInterface;

class Circle implements GeoAnalyzer{
	double radius;
	public double area(){
		return PI*radius*radius;
	}
	public double perimeter(){
		return 2*PI*radius;
	}
	
}