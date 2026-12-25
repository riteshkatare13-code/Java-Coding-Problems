import java.util.Scanner;

public class W02_P3{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the size of array :");
		int n = s.nextInt();
		System.out.print("Enter the elements of array :");
		int[] arr = new int[n];
		for(int i=0;i<n;i++){
			arr[i] = s.nextInt();
		}
		int max = arr[0];
		for(int i=1;i<n;i++){
			if(arr[i]>max)
				max = arr[i];	
		}
	System.out.println("Maximum element in given array is : "+max);	
	}
}