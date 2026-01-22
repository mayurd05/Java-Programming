 class members 
{
	public static void stuff() 
	{
		System.out.println("Stuff method");
	}
	public static void main(String []args){
		//stuff();//directly method name
	}

}
		//Members=>1.Data member 2.Function Member.
		 //2.Function member=>1.static 2.non static.
		 //1.Data member(variable)=>1.static 2.non static.
		 //i.static member=>static method,static variable,static block.
		 //static member is permanent member of the class,static member are belong to the class.
		 //compiler gives automatic memory allocation to the static member or it can load static member into memory.
		 //static memory is allocated to the memory in compile time.
		 //only one copy static member is genrated inside the memory.
		 //1.static method=>the method which can contain the static keyword is called static method.
		 //there are two ways to called static methods 1.directly(method name and called) 2.class name by using as reference.(classname.methodname();)

/*class HDFC
{

	public static void main(String[]args){
		members.stuff();
	}
}*/

class SBI
{
	public static void main(String[]args){
		members.stuff();//class name by using reference.
	}
}
