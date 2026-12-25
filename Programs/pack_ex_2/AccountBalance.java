import MyPack.Balance;

class AccountBalance{
	public static void main(String args[]){
		Balance Current[] = new Balance[3];
		Current[0] = new Balance("Elon Musk",12367.45);
		Current[1] = new Balance("Jhon Richard",0.0);
		Current[2] = new Balance("Jos Curran",90.89);
		for(int i=0;i<=3;i++)
			Current[i].show();
	}
}