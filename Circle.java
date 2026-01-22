import java.util.Scanner;
class Circle 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter radius");
		int rad=sc.nextInt();
		float pi=3.14f;
		float area=pi*pi*rad;
		System.out.println("Area of circle is : "+area);
	}
}
