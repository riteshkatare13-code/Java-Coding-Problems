interface GeoAnalyzer{
	final static float PI = 3.14F;
	float area();
	float perimeter();
}
class Circle implements GeoAnalyzer{
	float radius;
	Circle(float r){
		radius = r;
	}
	public float area(){
		return PI*radius*radius;
	}
	public float perimeter(){
		return 2*PI*radius;
	}
	
}
class Rectangle implements GeoAnalyzer{
	float length;
	float width;
	Rectangle(float l, float w){
		length = l;
		width = w;
	}
	public float area(){
		return length*width;
	}
	public float perimeter(){
		return 2*(length+width);
	}
}
class Ellipse implements GeoAnalyzer{
	float minor;
	float major;
	Ellipse(float a, float b){
		minor = a;
		major = b;
	}
	public float area(){
		return PI*a*b;
	}
	public float perimeter(){
		return PI*(a+b);
	}
}
class Geometry{
	static void display(float x, float y){
		System.out.println("Area = "+ x + "Perimeter = "+ y);
	}
	public static void main(String args[]){
		Circle c = new Circle(3.6);
		Rectangle r = new Rectangle(4.5, 6.8);
		Ellipse e = new Ellipse(2.3, 5.8);
		GeoAnalyzer geoItem;
		geoItem = c;
		display(geoItem.area(), geoItem.perimeter());
		geoItem = r;
		display(geoItem.area(), geoItem.perimeter());
		geoItem = e;
		display(geoItem.area(), geoItem.perimeter());
	}
}
		
