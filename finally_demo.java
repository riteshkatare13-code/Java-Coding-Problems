import java.util.Scanner;

class finally_demo{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Size of array :");
		int n = sc.nextInt();
		int arr[] = new int[4];
		try{
			for(int i=0;i<n;i++){
				arr[i] = sc.nextInt();
			}
			System.out.print("Elements of array : ");
			for(int i=0;i<n;i++){
				System.out.print(arr[i] + " ");
			}
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array index out of bound zala");
		}
		finally{
			System.out.println();
			System.out.println("Quit Program and reslove exception");
		}
	}
}