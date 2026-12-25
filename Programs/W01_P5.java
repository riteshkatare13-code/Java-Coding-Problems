import java.util.Scanner;

public class W01_P5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int number = 1;

while (number<=10){
  System.out.println(number*5);
  number=number+1;
}
in.close();
    }
}