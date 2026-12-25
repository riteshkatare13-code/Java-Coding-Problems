import java.util.Scanner;

class Circle10 {
    double x, y, r;

    public Circle10(double x, double y, double r) {
        this.x = x;
        this.y = y;
        this.r = r;
    }
	
    public void circlePosition(double a, double b) {
        double dx = a - this.x;
        double dy = b - this.y;
        double distance = Math.sqrt((dx * dx) + (dy * dy));

        if (distance < this.r) {
            System.out.println("Point is inside the circle");
        } else if (distance == this.r) {
            System.out.println("Point is on the circle");
        } else {
            System.out.println("Point is outside the circle");
        }
    }
}

class Demonstration101 {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter x-coordinate of circle: ");
        double circleX = s.nextDouble();
        System.out.print("Enter y-coordinate of circle: ");
        double circleY = s.nextDouble();
        System.out.print("Enter radius of circle: ");
        double circleR = s.nextDouble();

        Circle10 c = new Circle10(circleX, circleY, circleR);

        System.out.print("Enter x-coordinate of point: ");
        double pointA = s.nextDouble();
        System.out.print("Enter y-coordinate of point: ");
        double pointB = s.nextDouble();

        
        c.circlePosition(pointA, pointB);

        s.close();
    }
}