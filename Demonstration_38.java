import java.util.Scanner;

public class W01_P1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int number = in.nextInt();
		System.out.print("Enter an integer :");
if (number>0) {
  System.out.println("No. is positive");
}
else{
  System.out.println("No. is negative");
}