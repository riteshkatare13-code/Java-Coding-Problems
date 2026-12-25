import java.util.Scanner;

public class Demonstration_211{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the size of array :");
		int n = s.nextInt();
		System.out.println("Enter the elements of array :");
		int[] arr = new int[n];
		for(int i=0;i<n;i++){
			arr[i] = s.nextInt();
		}
		int sum = 0;
		for(int j=0;j<n;j++){
			sum = sum + arr[j];
		}
		int avg = sum/n;
		System.out.println("Average of elements in given array is : "+avg);
	}
}