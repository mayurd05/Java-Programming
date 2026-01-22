class Employee //Animal 
{
	/*Animal(){
		System.out.println("Non parameterized constructor...");
	}*/

	int eid;
	String ename;//instance variable

	Employee(int id , String name){
		eid=id;
		ename=name;
	}

	public void display(){
		System.out.println("Employee id "+eid+"Employee name "+ename);
	}

	public static void main(String[] args) 
	{
		//object ki property non static variable.
		//Constructor =constructor are use to intialized the properties of object/when we have to iniaitalize the properties of the particular object.
		/*Rules for constructor creation:
		1.constructor name sholud be same as class name.
		2.constructor does not return any value so constructor cannot contain return type.
		3.along with the constructor we can four access modifire public,private,protected,default.
		Syntax-> className(param)
		{
			SOP("Parametrized constructor");
		}
		*when the contrunctor is executed?
		--> During the object creatation constructor gets called.
		*Contructor has two types->1.parameterized 2.Non parameterized
		1.Non parameterized constructor/default->
		*/

		/*Animal a=new Animal();
		Animal a1=new Animal();
		Animal a2=new Animal();*/

		Employee e1=new Employee(101,"Mayur");
		e1.display();

		
		Employee e2=new Employee(102,"Krishna");
		e2.display();

		
		Employee e3=new Employee(103,"Ram");
		e3.display();
	}
}
