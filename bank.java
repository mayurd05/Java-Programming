import java.util.Scanner;
class task_bank 
{
	public static void withdraw(int wb){
		int cb=10000;
		if (cb>=wb)
		{
			cb=cb-wb;
			System.out.println("Withdraw Amount is: "+wb);
			System.out.println("Current Balance is: "+cb);
		}
		else{
			System.out.println("Insufficient Balance");
		}
	}
	public static void deposit(int dp){
		int cb=5000;
		cb=cb+dp;
		System.out.println("Deposit Amount is: "+dp);
		System.out.println("Current Balance is: "+cb);
	}
	public static void main(String[] args) 
	{
		System.out.println("1:Withdraw");
		System.out.println("2:Deposit");
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter your choice: ");
		int choice=sc.nextInt();
		if (choice==1)
		{
			System.out.println("Enter amount which u have to withdraw: ");
			int withdraw_amount=sc.nextInt();
			withdraw(withdraw_amount);
		}
		else if(choice==2){
			System.out.println("Enter amount which u have to deposit: ");
			int deposit_amount=sc.nextInt();
			deposit(deposit_amount);
		}
		else {
			System.out.println("Invalid Choice");
		}
	}
}


