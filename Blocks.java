class Blocks
{
	static{
		System.out.println("if the method can contain the static keyword is called as static method");
	}
	static{
		System.out.println("we can write the business logic which is common all for the end user then can go with static blocks");
	}
	static{
		System.out.println("if class can contain multiple static keyword then orderd of execution top to bottom");
	}
	static{
		System.out.println("Static block executed only once in application life cylce");
	}

	static{
		System.out.println("Static blocks always executed before the main method");
	}
	static{
		System.out.println("Static block - 3");
	}
	public static void main(String[] args) 
	{
		 /*Blocks in java :-1.static blocks.2.non static blocks.
		 1.static block => if block can contain and static keyword is called static block.
		 * we can write the business logic which is common for all the end user then can go for static block.
		 *static block executed only once in application life cycle.
		 *if class can contain multiple static block then orderd of execution is top to bottom.
		 *we can initialize the static variable into static block.
		*/
		
		System.out.println("Main method");
	}
	static{
		System.out.println("Static block-2");
	}
}
