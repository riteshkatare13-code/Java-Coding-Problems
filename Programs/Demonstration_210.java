import java.util.Scanner;

public class Demonstration_210{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the size of array :");
		int n = s.nextInt();
		System.out.println("Enter the elements of array :");
		int[] arr = new int[n];
		for(int i=0;i<n;i++){
			arr[i] = s.nextInt();
		}
		int min = arr[0];
		for(int i=1;i<n;i++){
			if(arr[i]<min)
				min = arr[i];	
		}
	System.out.println("Mimimum element in given array is : "+min);	
	}
}