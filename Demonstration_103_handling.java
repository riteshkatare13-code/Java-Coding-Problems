public class Demonstration_103_handling{
	static int anyFunction(int x, int y){
		try{
			int a = x/y;
		    return a;
		}
		catch(ArithmeticException e){
			System.out.println("Invalid Input...!");
		}
		return 0;
	}
	public static void main(String args[]){
		int a,b, result;
		a = 0;
		b = 0;
		try{
			a = Integer.parseInt(args[0]);
		    b = Integer.parseInt(args[1]);
		}catch(Exception e){}
		result = anyFunction(a,b);
		System.out.println("\nResult : " + result);
	}
}