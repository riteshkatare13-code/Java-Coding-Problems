class point {
	int x,y;
	void setPoint( int a, int b) {
		x = a;
		y = b;
	}
}

class Demonstration_36 {
	public static void main(String args[]){
		float distance;
	    point p = new point();
	    p.setPoint(15, 20);
	    System.out.println(" x = "+ p.x);
	    System.out.println(" y = "+ p.y);
	}
}
