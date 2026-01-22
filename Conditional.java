class Conditional 
{
	public static void main(String[] args) 
	{
		/*int bill=6000;
		if (bill>=5000)
		{
			System.out.println("Congratulation! you get reward  ");
		}*/

		/*int age=21;
		float weight=40;
		if (age>=18 && weight>=50.)
		{
			System.out.println("Eligible for blood donation");
		}
		else{
			System.out.println("Not Eligible for blood donation");
		}*/

		/*int cb=500;
		float wb=100;
		if (cb>=wb)
		{
			System.out.println("Withdraw the money");
		}
		else{
			System.out.println("Your current balance is low");
		}*/

		/*int no=12;
		if (no%2==0)
		{
			System.out.println("Even");
		}
		else{
			System.out.println("Odd");
		}*/

	/*int num=55;
	if (num%5==0 && num%11==0)
	{
		System.out.println("Divisible by 5 or 11");
	}
	else{
		System.out.println("Not divisible by 5 or 11");
	}*/

//else if ladder=> more than on condn and each condn having differnt o/p. 
	
	/*int per=90;
	if (per>=90)
	{
		System.out.println("Grade A");
	}
	else if (per>=80)
	{
		System.out.println("Grade B");
	}
	else if (per>=70)
	{
		System.out.println("Grade C");
	}
	else if (per>=35)
	{
		System.out.println("Pass");
	}
	else{
		System.out.println("Fail");
	}*/

	/*int no= 0;
	if (no>0)
	{
		System.out.println("Positive Number");
	}
	else if (no<0)
	{
		System.out.println("Negative Number");
	}
	else{
		System.out.println("Zero");
	}*/

//wajp to calculate profit and loss.
int cp=400;
int sp=200;
if (cp<sp)
{
	int Profit=sp-cp;
	System.out.println("Profit Amount is : "+Profit);
}
else if (cp>sp)
{
	int Loss=cp-sp;
	System.out.println("Loss Amount is : "+Loss);
}
else{
	System.out.println("Khaya piya kuch nhi glass phoda charana");
}
		

	}
}
