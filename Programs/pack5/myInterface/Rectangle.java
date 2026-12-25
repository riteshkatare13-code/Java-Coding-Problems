package myInterface;

class Rectangle implements GeoAnalyzer{
	double length;
	double width;
	public double area(){
		return length*width;
	}
	public double perimeter(){
		return 2*(length+width);
	}
}