class return_string
{
	//wajp to create a one mehtod which will two int num perform the addition and return the result in the string format.
	public static String add(int a,int b){
	String sum= ""+(a+b);
		return sum;
	}
	public static void main(String[] args) 
	{
		 String s=add(10,30);
		 System.out.println(s+10);
	}
}
