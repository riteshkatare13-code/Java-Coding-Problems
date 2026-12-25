class Multicatch_handling {
	public static void main(String args[]){
		int i = args.length;
		try{
			String myString[] = new String[i];
		    if(args[0].equals("Java"))
			   System.out.println("First Word In Java...!");
		    System.out.println("Number of Arguments = "+i);
		    int x = 18/i;
		    int y[] = {555,999};
		    y[i] = x;
		}
		catch(NullPointerException e){
			System.out.println("A null pointer exception : "+e);
		}
		catch(ArithmeticException e){
			System.out.println("Divide by Zero : "+e);
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Array Index Out Of Bound : "+e);
		}
		catch(Exception e){
			System.out.println("General Error " + e);
		}
	}
}