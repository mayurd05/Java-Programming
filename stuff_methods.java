class stuff_methods
{
		//stack is memory.which can hold the ordered of execution in java LIFO.
		public static void stuff(){
			System.out.println("Stuff method");
		}
		public static void doStuff(){
			stuff();
			System.out.println("do stuff mehtod");

		}
		public static void doMoreStuff(){
			System.out.println("Do more stufff");
		}
		public static void main(String[]args){
			doMoreStuff();
			System.out.println("All the stuff methods");
		}
}

/*class bhai
{
	public static void behen(){
		System.out.println("Behen call kar rahi hai");
	}
	public static void dusreKiBehen(){
		behen();
		System.out.println("Dusre ki behen bula rahi hai");
	}
	public static void teriBehen(){
		dusreKiBehen();
		System.out.println("Teri behen bula rahi hai");
	}
	public static void main (String[]args){
		teriBehen();
		System.out.println("Sabki behen aa rahi hai");
	}
}
*/

