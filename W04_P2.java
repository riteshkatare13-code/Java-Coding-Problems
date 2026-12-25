import java.util.Scanner;

public class W04_P2{
	static class Car{
		public int speed;
		Car(int s){
			speed = s;
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the speed value : ");
		int s = sc.nextInt();
		Car c = new Car(s);
		System.out.println("Speed is : "+c.speed);
	}
}