import java.util.Scanner;
class ReverseString{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println("The String is : "+s);
		char[] arr = s.toCharArray();
		for(int j=s.length() - 1;j>=0;j--){
			System.out.print(arr[j]);
		}
	}
}