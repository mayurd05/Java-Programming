import java.util.Scanner;
class array_key 
{
	//wajp to create a one method which will accept the int array and int key check the perticular key present inside the array or not if it is a present return index position then it is not -1.
	public static int linearSearch(int[]b,int key ){
		for (int i=0;i<b.length ;i++ )
		{
			if(b[i]==key){
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) 
	{
		int b[]={10,11,23,34,56,67};
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a number");
		int k=sc.nextInt();
		int index=linearSearch(b,k);
		if (index==-1)
		{
			System.out.println("key is not present in the array");
		}
		else{
			System.out.println("key is present at "+index+" index position");
		}
	}
}
