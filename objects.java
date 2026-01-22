class objects
{
	public void write(){
		System.out.println("Write method");
	}
	
		//class is a template to creation of object.
		//object is real world enetity which is having some property and behaviour.
		//properties is nothing but non static variale.
		//emp property => emp_id, emp_name ,mobile no.
		//functionality of stud obj=>read,write,funcality in non static method.
		/*why we are creating object in java?
		=>to load the non static member load the memory so we are created object,non static member is belong to the object*/
		//new keyword responsible to allocated a dynamic memory.
		//non static object is during to the run time
		/*syntax
		classname obj-ref-var=new_key classname();
		student st=new Student();
					|		|
				Dynamic_mem	constructor
		*/
		//object is stored inside the Heap memory,heap is not permanent memory.
		//obj-ref-var acts as remote we can access the functinality of object.
		public static void main(String[] args) 
	{
			Student st=new Student();
			st.write();

			Student s1=new Student();
			s1.write();

			Student s3=new Student();
			s3.write();

			Student sc=new Student();
			sc.write();

	}
}
