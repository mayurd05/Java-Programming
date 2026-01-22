import java.util.Scanner;
class practise 
{
	public static void main(String[] args) 
	{
		//reverse no.
		 /*Scanner sc = new Scanner (System.in);
		 System.out.println("Enter any number: ");
			int no=sc.nextInt();
			int rev=0;
			int rem=0;
			while (no!=0)
			{
				rem=no%10;
				rev=rev*10+rem;
				no=no/10;
			}
			System.out.println(rev);*/

			//armstrong no
			/*Scanner sc = new Scanner (System.in);
			System.out.println("Enter any number: ");
			int num = sc.nextInt();
			int no=num;
			int rem=0;
			int rev=0;
			int armstrong=0;
			while(no!=0){
				rem=no%10;
				armstrong=armstrong+rem*rem*rem;
				no=no/10;
			}
			System.out.println(armstrong);
			if (num==armstrong)
			{
				System.out.println("Number is armstrong");
			}
			else{
				System.out.println("Number is not armstrong");
			}*/

			//palindrome no
			/*Scanner sc = new Scanner (System.in);
			System.out.println("Enter any number: ");
			int no=sc.nextInt();
			int temp=no;
			int rem=0;
			int rev=0;
			while(temp!=0){
				rem=temp%10;
				rev=rev*10+rem;
				temp=temp/10;
			}
			System.out.println(rev);
			if (no==rev)
			{
				System.out.println("Number is palindrome");

			}
			else{
				System.out.println("number is not palindrome");
			}*/

			//prime no
			/*Scanner sc = new Scanner (System.in);
			System.out.println("Enter any number");
			int no=sc.nextInt();
			int temp=0;
			for (int i=2;i<no ;i++)
			{
				if (no%i==0)
				{
					temp=temp+1;
				}
			}
			if (temp==0)
			{
				System.out.println("Prime Number");
			}
			else{
				System.out.println("Not a prime number");
			}*/
		
		//factorial no
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter any number");
		int no=sc.nextInt();
		int factorial=1;
		for (int i=1;i<=no ;i++ )
		{
			factorial = factorial*i;
		}
		System.out.println(factorial);


	}
}
