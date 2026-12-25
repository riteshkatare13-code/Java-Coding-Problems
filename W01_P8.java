import java.util.Scanner;
public class W01_P8 { 
   public static void main(String[] strings) {
       double width ;
       double height;
       Scanner in = new Scanner(System.in);
	   System.out.print("Enter the width of rectangle :");
       width = in.nextDouble();
	   System.out.print("Enter the height of rectangle :");
       height = in.nextDouble();
	   double perimeter = 2*(height+width);
       double area = width*height;
       System.out.printf("Perimeter is 2*(%.1f + %.1f) = %.2f%n", height, width, perimeter);
       System.out.printf("Area is %.1f * %.1f = %.2f%n", width, height, area);
   }
}