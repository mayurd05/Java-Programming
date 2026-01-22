class conditional_keyword 
{
	public static void main(String[] args) 
	{
		 //break keyword => break keyword can be used to stop execution forcefully.
		//after the break keyword we can't write anything,otherwise compile give me error. 
		/*for (int i=1;i<=10 ;i++ )
		{
			if (i==5)
			{
				break;
			}
			System.out.println(i);
		}*/

		//continue keyword =>when we won't to skip the iteration then i can go for continue keyword.
		//we cannot write after continue keyword.
	
		/*for (int i=1;i<=10 ;i++ )
		{
			if (i==7)
			{
				continue;
			}
			System.out.println(i);
		}*/

		for (int i=1;i<=10 ;i++ )
		{
			if (i==5)
			{
				continue;//skip 5.
			}
			else if (i==7)
			{
				break;//stop the iteration at 7.
			}
			System.out.println(i);
		}
	//we can break,continue keyword are only used inside a looping statement.
	}
}
