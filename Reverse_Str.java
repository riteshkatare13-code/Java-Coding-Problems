import java.util.Scanner;

public class Reverse_Str{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String : -- ");
		String str = sc.nextLine();
		System.out.println("-------------------- ");
		String str_og = str.toLowerCase();
		StringBuilder reverse = new StringBuilder();
		for(int i = str_og.length() - 1; i>=0 ; i--){
			reverse.append(str_og.charAt(i));
		}
		String reverse_str = reverse.toString();
		System.out.println("Reversed Version Of Given String :-- "+ reverse_str);
	}
}