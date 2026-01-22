class arr_assignment 
{
	public static void main(String[] args) 
	{
		//Ascending Order...
		/*int a[]={12,44,23,78,34,56};
		for (int i=0;i<a.length ;i++ )
		{
			for (int j=i+1;j<a.length;j++ )
			{
				int temp;
				if (a[i]>a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			System.out.println(a[i]);
		}*/
		//i can compare the first two no. agar first no second no se greater hai toh me swap krunga.
		/*12 11 8 9
		11 12 8 9 
		11 8 12 9
		8 11 12 9
		8 11 9 12
Final - 8 9 11 12*/

		//Descending Order...
			/*int a[]={12,44,23,78,34,56};
		for (int i=0;i<a.length ;i++ )
		{
			for (int j=i+1;j<a.length;j++ )
			{
				int temp;
				if (a[i]<a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			System.out.println(a[i]);
		}*/

		//2nd largest number...
		/*int a[]={12,44,23,78,34,56};
		for (int i=0;i<a.length ;i++ )
		{
			for (int j=i+1;j<a.length;j++ )
			{
				int temp;
				if (a[i]<a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			System.out.println("2nd largest in array is : "+a[1]);
		}*/

		//find duplicate no
		/*	int a[]={12,44,23,78,34,56,12};
		for (int i=0;i<a.length ;i++ )
		{
			for (int j=i+1;j<a.length;j++ )
			{
				if (a[i]==a[j])
				{
				System.out.println("Duplicates Numbers Are : "+a[i]);
				}
				 
			}

		}*/
		//{10,13,10,12};
		/*i can compare first no to second no,if number is equal then print the duplicate no.
		 outer for loop check the condition. 
		0<4 true;
		i=0;[10]
		inner for loop j=i+1;
		j=1;[13]
		10==13;false
		j==2;[10]
		10==10;true =sop(a[i])
		j==3;[12]
		10==12;false

		outer loop 1<4 true;
		i=1;[13]
		inner for loop j=i+1;
		j=2;[10]
		13==10;false
		j=3;[12]
		13==12;false

		etc.for loop chalata rehega jab tak outer ki condition satisfied nhi ho jati tab tak.*/
	
	
	//unique no.
	/*int a[]={10,23,45,10,34};
	for (int i=0;i<a.length ;i++ )
	{
		for (int j=i+1;j<a.length ;j++ )
		{
			if (a[i]!=a[j])
			{
				a[i]=-1;
				a[j]=-1;
			}
		}
		if (a[i]==-1)
		{
			System.out.println("Unique no are :"+a[i]);
		}
	}*/
	


	}
}
