import java.util.Scanner;

public class W01_PN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
		System.out.print("Enter the Number :");
		int mul = in.nextInt();
        int number = 1;

while (number<=10){
  System.out.println(number*mul);
  number=number+1;
}
in.close();
    }
}