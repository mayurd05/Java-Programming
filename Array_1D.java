import java.util.Scanner;
class Array_1D 
{
	public static void main(String[] args) 
	{
		 //DSA => How we can store that data or representation of data.
		 //Array => Array is DSA where we can multiple data for same type inside a single variable.
		 //Array => Primitive Array or Non-primitive array.
		/*Primitive Array =
			Adv.
			1.Reduce the code complexity.
			2.Array element or data can be store index base position contigusous memory location index position start from 0.
			3.Q.why index position start from 0 not for 1?
			=>Searching is easy 
			Arrys is index base DSA.
			4..Sorting is easy.
			5.we can store multiple data.
			6.less memory*/

			//Q.when  can use array dsa.
			//when we know the size in advanced.size of array is fixed.
			//we cannot increase or decrease size of array during run time.
			//Array List => default size is 10.we will store 11 element so array list increment the size internally.
			//DisAdv.=> Array size is fixed.

			//How we can create Array in java.
			//1.when we know the size in advanced.
			//*.array literals.

			//1.array declaration. datatype [] arr-ref var;
			//eg.int [] a ; int a [];
			//2.size allocation. a = new int [5];
			//new keyword used to allocate dyanmic memory.
			//3.initialization.a[0]=10 a[1]=20 a[4]=50;

			/*int a[];//declartion.
			a=new int [5];//size allocation.
			a[0]=10;//value initialization.
			a[1]=20;
			a[2]=30;
			a[3]=40;
			a[4]=50;
			System.out.println("Access the element at third position:"+a[3]);*/
	
			/*int b[]=new int [4];
			b[0]=10;
			b[1]=20;
			b[2]=30;
			b[3]=40;
			System.out.println("Access the all element from given array:");
			for (int i=0;i<4;i++ )
			{
				System.out.println(b[i]);
			}*/
			
			//length variable in array when we have to find of given array so use length variable return int value eg. a.length,
			//Array literals. datatype[]arr.ref.var={v1,v2,..v5}
			
			/*int b[]={22,38,37,46,51,54};
			for (int i=0;i<b.length ;i++ )
			{
				System.out.println(b[i]);
			}*/

			/*int a[]=new int[5];
			a[0]=23;
			a[1]=34;
			a[2]=45;
			System.out.println("Array :");
			for (int i=0;i<a.length ;i++ )
			{
				System.out.println(a[i]);
			}*/
			
			/*Scanner sc = new Scanner(System.in);
			System.out.println("Enter a value : ");
			int a=sc.nextInt();

			Scanner ss= new Scanner (System.in);
			System.out.println("Enter b value : ");
			int b=ss.nextInt();

			Scanner cc=new Scanner(System.in);
			System.out.println("Enter c value : ");
			int c=cc.nextInt();

			int arr[]= new int [3];
			arr[0]=a;
			arr[1]=b;
			arr[2]=c;

			for (int i=0;i<arr.length;i++ )
			{
				System.out.print(arr[i]);
			}*/

			//int a[]={12,23,45,56,78,99};
			//System.out.println(a[0]);
			/*for (int i=0;i<a.length ;i++ )
			{
				System.out.println(a[i]);
			}*/
			
			/*int i=0;
			while (i<a.length)
			{
				System.out.println(a[i]);
				i++;
			}*/
			
			int a[]=new int [5];
			a[0]=1;
			a[1]=2;
			a[2]=3;
			a[3]=4;
			a[4]=5;
			System.out.println(a[0]);
				
			

	}
}
