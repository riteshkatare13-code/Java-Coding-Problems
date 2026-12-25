class MultiCatch{
	public static void main(String args[]){
		int i = args.length;
		String myString[] = new String[i];
		myString[0] = args[0];
		if(args[0].equals("Java")){
			System.out.println("First Word In Java...!");
		}
		System.out.println("Number of Arguments = "+i);
		int x = 18/i;
		int y[] = {555,999};
		y[i] = x;
	}
}