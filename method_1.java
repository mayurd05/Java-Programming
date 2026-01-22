class method_1
{
	//wajp to create a one method which will accept 3 int no. return the maximum between 3 numbers.if all the are equal then return -1 
	public static int max(int a,int b, int c){
		if (a>b && a>c)
		{
			return a;
		}
		else if (b>a && b>c)
		{
			return b;
		}
		else if (c>a && c>b)
		{
			return c;
		}
		return -1;
	}
	public static void main(String[] args) 
	{
		int s=max(20,20,20);
		if (s==-1)
		{
			System.out.println("all the number are equal");
		}
		else{
			System.out.println("max number is:"+s);
	}
}
}