import java.util.Scanner;
class  typecasting
{
	public static void main(String[] args) 
	{
		/*Scanner sc= new Scanner (System.in);
		System.out.println("Enter Your Name:");
		String name=sc.next();
		System.out.println("Welcome:"+name); */
		//next() method only one word read by the perticular next mehtod.
		
		/*Scanner sc= new Scanner (System.in);
		System.out.println("Enter Your Name:");
		String name=sc.nextLine();
		System.out.println("Welcome:"+name);*/
		//nextLine() method when we have whole string then i can go with nextLine() method.
		
		//casting to convert one form to another form.
		//typecasting is convert one datatype to another.
		//typecasting => primitive TC and Non-primitive TC.
		//Primitive TC = if we convert one datatype into another datatype. eg.int>float;
		//Non-primitive TC = to convert one java object to another java object or class to another class.
		//Non-primitive TC = upcasting and downcasting.
		//Primitive TC = Narrowing and widening.
		//widening =it is process to convert small datatype into larger datatype.
		//byte>short>char>int>float>double>long.
		/*eg.char ch='a'; //2 byte.	
		int a=ch;*/	//4 byte.	ascii=a-97;
		//System.out.println(a);
		/*float f=123.45f;
		double d=f;
		System.out.println(d);*/
		//2.widening is automatically done by compiler so that why implicit type conversion(internally).
		//3.no data loss.
		/*eg.int i =123;
		float f=i;
		System.out.println(f);*/
		//implicit type conversion => if compiler does this thing automatically.
		
		//boolean is not a part of casting.
		
		//Narrowing => to convert larger datatype into smaller one forcefully.
		//long>double>float>int>char>short>byte.
		//Type cast operator => (datatype).
		/*eg.int a = 98;//4 byte
		char c=(char)'a';//2 byte
		System.out.println(c);*/
		//2.when we are using narrowing data can be loss.
		//3.it is exlipict type conversion forcefully conversion.
		/*int i=98;
		char ch=(char)i;
		System.out.println(ch);*/
		
		/*float f=23.50f;
		int i = (int)f;
		System.out.println(i);*/

		// javascript convert datatype using this fun parseint.

		int i=456;
		float f=i;
		System.out.println(f);

		float f1=478.89f;
		short s=(short)f1;
		System.out.println(s);

	}
}
