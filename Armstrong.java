class Armstrong 
{
	public static void main(String[] args) 
	{
		int a=153;
		int num=a;
		int rem=0;
		int armstrong=0;
		while (num!=0)
		{
			rem=num%10;
			armstrong=armstrong+rem*rem*rem;
			num=num/10;
		}
		System.out.println(armstrong);
		if (armstrong==a)
		{
			System.out.println("Number is armstrong");
		}
		else{
			System.out.println("Number is not armstrong");
		}
		
	}
}
