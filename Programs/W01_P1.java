import java.util.Scanner;

public class W01_P1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
		System.out.print("Enter an integer :");
        int number = in.nextInt();
if (number>0) {
  System.out.println("No. is positive");
}else{
  System.out.println("No. is negative");
}
in.close();
    }
}
