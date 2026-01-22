class Array_2D 
{
	public static void main(String[] args) 
	{
		/*Q.when array index bounds of exception?
	 * -->if i am accessing the index position which is not present in the given array  
	 or if we can access the -1 position in array then we are getting array index out of bounds exception
	 its runtime error which is thrown by the jvm.
	 */
		//1D array - we can store the data in row that called as one dimensional array.
		/*2D array - we can store the data in rows and columns called two dimensional array.
			
			0 1 2 (column)
		0[10,20,30]  
		(0,0)(0,1)(0,3)
  (row)	1[40,50,60]
  		(1,0)(1,1)(1,2)
		2[70,80,90]
		(2,0)(2,1)(2,2)

		1.when we know the size in advanced.
		 *create an 2D array
		 i.int a[][]--declaration
		 2.a=new [3][3]--size allocation
		 int a[][]=new int [3][3]; //same at a time.
		 3.a[0][0]=10;--initialize;
		 	a[0][1]=20;
			a[0][2]=30;
		 */
		 /*Array literals
			int a[][]={{10,20,30},{40,50,60},{70,80,90}};
						row 1      row 2      row 3
		 */

		/*int a[][]=new int [3][3];
		a[0][0]=10;
		a[0][1]=20;
		a[0][2]=30;

		a[1][0]=40;
		a[1][1]=50;
		a[1][2]=60;

		a[2][0]=70;
		a[2][1]=80;
		a[2][2]=90;

		//System.out.println(a[1][1]);

		for (int i=0;i<a.length ;i++ )
		{
			for (int j=0;j<a.length ;j++ )
			{
				System.out.println(""+a[i][j]);
			}
		}*/
	
	/*int b[][]={{10,20,30},{40,50,60},{70,80,90}};
	
	for (int i=0;i<b.length ;i++ )
	{
		for (int j=0;j<b.length ;j++ )
		{
			System.out.println(b[i][j]);
		}
	}*/

//wajp to perform addition of two matrices.
	int a[][]={{10,20},{30,40}};
	int b[][]={{50,60},{70,80}};
	for (int i=0;i<a.length ;i++ )
	{
	 
		for (int j=0;j<b.length ;j++ )
		{
			 
			System.out.println(a[i][j]+b[i][j]);
		}
	}

	}
}
