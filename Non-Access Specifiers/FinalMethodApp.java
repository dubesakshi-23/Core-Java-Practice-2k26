class A
{
	final void show(){	//cannot overriden
		System.out.println("I am A show()");
	}
}
class B extends A
{
	//CT Error
	/*void show(){
		System.out.println("I am B show()");
	}*/
	
	void B()
	{	super.show();
		System.out.println("I am method B");
	}
}
public class FinalMethodApp
{
	public static void main(String x[])
	{
		B b = new B();
		b.B();
	}
}