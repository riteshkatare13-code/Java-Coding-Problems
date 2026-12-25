import java.util.Scanner;

public class W01_P2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
		System.out.print("Enter the radius of cylinder :");
        double radius = in.nextDouble();
		System.out.print("Enter the height of cylinder :");
        double height = in.nextDouble();
		double volume = 3.14*radius*radius*height;
		System.out.printf("Volume is: %.2f", volume);
    in.close();
  }
}