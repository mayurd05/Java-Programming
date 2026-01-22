class array_key 
{
	//wajp to create  a one method which will accept the int array and int key check the perticular key present inside the arry or not if it is a present return index position then it is not -1.
	public static void linerSearch(int[]b,int key ){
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
		int a[]={10,11,23,34,56,67};
		int k=11;
		int index=linerSearch(a,k);
		if (index==-1)
		{
			System.out.println("key is not present in the array");
		}
		else{
			System.out.println("key is present at "+index+"index position");
		}
	}
}
