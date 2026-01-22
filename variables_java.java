class variables_java
{

	static{
		display();
		System.out.println("Static block");//2
	}
	{
		display();
		System.out.println("non static block");
	}

/*public class Product 
{

	int product_id = 101;//instances of variable
	String product_name="Laptop";*/
	
		 /*
		 Types of variable:
		 1.local variable.
		 *the variable which is declared inside the main method is called as local variable.
		 *we cannot access those variable from outside of the block.
		 *local variable does not contain the default value

		2.global variable.
		*The variable which is declared inside class
		block and outside of the method block is called as 
		global variable.
		*global variable can contain deffault value is int 0 , string null
		*1.static variable.is also called as class variable
		*2 instances/Non static variable.is also called as object variable.
		instances are object.
		*the variable which is vary object to object is called as non static variable and the 
		variable does not contain static keyword
		 */
		
			public static void display(){
				//int a=10;//local variable
				//System.out.println(a);
				System.out.println("static method");//1
			}
		
			public static void main(String []args){
				display();
				//int a=20;//local variable 
				//Product p=new Product();
				//System.out.println("Product id is:"+p.product_id);
				//System.out.println("Product name is :"+p.product_name);
				System.out.println("main method");
				/*Rules of accessbility of static members---
				*can we access static method from static block?
				--YES.
				*can we access static method from non static block?
				--YES.
				*can we access static method from non static method?
				--YES.
				*can we access non static method from static method?
				--NO, we cannot access a non static member inside static method/block.
				*can we access non static member from non static method?
				--YES
				*/
				Product p=new Product();
				System.out.println("non main method");
			}
		}
}

