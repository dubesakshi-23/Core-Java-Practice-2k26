abstract class A
{
	abstract void show1();
	abstract void show2();
	abstract void show3();
	abstract void show4();
	abstract void show5();
}
class D extends A
{
	void show1(){}
	void show2(){}
	void show3(){}
	void show4(){}
	void show5(){}
}
class B extends D
{
	void show1()
	{
		System.out.println("I am B class show1().");
	}
}
class C extends D
{
	void show2()
	{
		System.out.println("T am C class show2().");
	}
	void show4()
	{
		System.out.println("Hhhaaaapppyyyy..!");
	}
}
public class AdapterClassApp
{
	public static void main(String x[])
	{
		B b = new B();
		b.show1();
		
		C c = new C();
		c.show2();
		c.show4();
	}
}