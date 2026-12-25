class Point2D{
	int x;
	int y;
	void display(){
		System.out.println("x = "+ x + ",y = "+ y);
	}
}
class Point3D extends Point2D{
		int z;
		void display(){
			System.out.println("x = "+x +",y = "+y +",z = "+z);
		}
}
class SimpleInheritance {
	public static void main(String args[]){
		Point2D p = new Point2D();
		p.x = 10;
		p.y = 20;
		Point3D q = new Point3D();
		q.x = 30;
		q.y = 40;
		q.z = 50;
		System.out.println("Point2D is :");
		p.display();
		System.out.println("Point3D is :");
		q.display();
	}
}