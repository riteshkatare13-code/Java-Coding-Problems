import myShapes.*;

public class GeoDemo{
	public static void main(String args[]){
		Geometry[] geoObjects = new Geometry[3];
		geoObjects [0] = new Circle(2.0);
		geoObjects [1] = new Rectangle(4.0, 6.0);
		geoObjects [2] = new Ellipse(1.0, 3.0);
		System.out.println("Area Of Circle is = "+ geoObjects[0].area());
		System.out.println("Area Of Rectangle is = "+ geoObjects[1].area());
		System.out.println("Area Of Ellipse is = "+ geoObjects[2].area());
		double TotalArea = 0;
		for(int i=0;i<3;i++){
			TotalArea = TotalArea + geoObjects[i].area();
		}
		System.out.println("Total Area is = "+ TotalArea);
	}
}