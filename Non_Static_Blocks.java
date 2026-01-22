class Non_Static_Blocks
{
	/*static{
		System.out.println("static block");
	}
	{
		System.out.println("Non Static Block");
	}*/
	public void demo(){
		System.out.println("Non static method");
	}
	public void nsb(){
		System.out.println("Another non static block/method");
	}
	public static void main(String[] args) 
	{
		//Non_Static_Blocks b=new Non_Static_Blocks();
		Non_Static_Blocks b1=new Non_Static_Blocks();
		b1.demo();
		Non_Static_Blocks b2=new Non_Static_Blocks();
		b2.demo();
		Non_Static_Blocks b3=new Non_Static_Blocks();
		b3.nsb();
		System.out.println("Main method");
		/*Non Static block :- The block which does not contain static keyword.
		*we can write the business logic which is common for all the objects then we can gives a non static block.
		*Non static block executed multiple times depends upon the object creation.
		*we can initialize non static variable for non static blocks.
		*/ 

	}
}
