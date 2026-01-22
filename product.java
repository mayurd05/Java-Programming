public class Product 
{

	int product_id = 101;
	String product_name="Laptop";
	
		 /*
		 Types of variable:
		 1.local variable.
		 *the variable which is declared inside the main method is called as local variable.
		 *we cannot access those variable from outside of the block.
		
		2.global variable.
		*The variable which is declared inside class
		block and outside of the method block is called as 
		global variable.
		*1.static variable.is also called as class variable
		*2 instances/Non static variable.is also called as object variable.
		instances are object.
		*the variable which is vary object to object is called as non static variable and the 
		variable does not contain static keyword
		 */
		
			public static void display(){
				int a=10;//local variable
				System.out.println(a);
			}
		
			public static void main(String []args){
				display();
				//int a=20;//local variable 
				Product p=new Product();
				System.out.println("Product id is:"+p.product_id);
				System.out.println("Product name is :"+p.product_name);
			}
		}
	

