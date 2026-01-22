class add_method
{
	public static void addition(int a,int b){
		int sum=a+b;
		System.out.println("Addition is: "+sum);
  	}
	public static void substraction(int c,int d){
		int sub=c-d;
		System.out.println("Substraction is: "+substraction);
	}
	public static void multiplication(int e,int f){
		int mul=e*f;
		System.out.println("Multiplication is: "+multiplication);
	}
	public static void division(int g,int h){
		int div=g/h;
		System.out.println("Division is: "+division);
	} 
	public static void main(String[]args){
		addition(34,45);
		addition(67,89);
		substraction(45,22);
		substraction(89,23);
		multiplication(22,32);
		multiplication(11,11);
		division(30,70);
		division(20,60);
	}
}