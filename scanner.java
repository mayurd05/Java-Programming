import java.util.Scanner;
class scanner
{
	public static void main(String[] args) 
	{
		//when the developer passes the value and input is called hardcoded value and input.
		//scanner class => inside the scanner class certain methods that method read those input.eg.nextInt() read the integar value.
		//two types of package 1.internal 2.external
		//1.internal package => provided by java,
		//2.external package => create by developer.
		//steps to take user input from in java.
		//1.import the package. where scanner class is present.import java.util.scanner
		//2.create the object of scanner class.eg.scanner sc=new scanner(system.in);
		//3.methods for int input => nextInt(),nextLong(),nextByte(),nextShort(), Float input => nextFloat(),nextDouble(),bool input => nextBoolean(), 
		//String input => next()-gives single word for input,nextLine()-gives whole contain as input; 
		// Char input => No method for char input.
		
		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age: ");
		int age=sc.nextInt();
		if (age>=18)
		{
			System.out.println("Eligible for voting");
		}
		else{
			System.out.println("Not eligible for voting");
		}*/

		/*Scanner sc = new Scanner(System.in);
		System.out.println("Enter any short number");
		short sh=sc.nextShort();*/

		/*Scanner sc = new Scanner (System.in);
		System.out.println("Enter a byte number");
		byte by=sc.nextByte();*/

		/*Scanner sc=new Scanner (System.in);
		System.out.println("Enter a long number");
		long ln=sc.nextLong();*/

		/*Scanner sc=new Scanner (System.in);
		System.out.println("Enter a Float number");
		float ft=sc.nextFloat();*/

		/*Scanner sc=new Scanner (System.in);
		System.out.println("Enter a double number");
		double db=sc.nextDouble();*/

		/*Scanner sc=new Scanner (System.in);
		System.out.println("Enter a value");
		boolean bl=sc.nextBoolean();*/

		/*Scanner sc = new Scanner (System.in);
		System.out.println("Enter a single value");
		String s1=sc.next();*/

		/*Scanner sc = new Scanner (System.in);
		System.out.println("Enter a single value");
		String s2=sc.nextLine();*/
	}
}
