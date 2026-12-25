class Demonstration_1011a_handling{
	public static void main(String args[]){
		try{
			int a = args.length;
		    int b = 42 / a;
		    System.out.println("a = " + a);
			if(a==1)
			a = a/(a-1);
		try{
			if(a==2){
			int c[ ] = { 1 };
		    c[2] = 99;
			}
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array Index Out Of Bound");
		}
		}catch(ArithmeticException e){
			System.out.println("Divide by 0 error");
		}
	}
}