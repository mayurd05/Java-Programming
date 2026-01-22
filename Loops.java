class Loops 
{
	public static void main(String[] args) 
	{
		//when i want to perform the same operation multiple time, then i can go with looping statement.
		//1.while loop.
		//2.do while loop.
		//3.for loop.
		//4.for each loop.

		//while loop.
		//entry control loop first will check the condn.
		//while loop cannot access false condn.
		//when we don't know the iteration count then i can go for the while loop.
		//when we perform databases operation.when we have to read from database,when we have read the data from file.
		/*while (condition)
		{
			statement
		}*/

		/*int i=1;
		while(i<=10){
			System.out.println(i);
			i++;
		}*/

		//do while loop
		//exit control loop,we can check the condn at last.
		//do while can print one false condn.
		/*do{
			statement
		}
		while(condition);*/

		/*int i=1;
		do{
			System.out.println(i);
			i++;
		}while(i<=10);*/

		//for loop
		//when we know the iteration count in advanced.
		/*for (initialization/start;conditions/end;inc/dec)
		{
			statement
		}*/

		for (int i=1;i<=10 ;i++ )
		{
			System.out.println(i);
		}



	
	}

}
