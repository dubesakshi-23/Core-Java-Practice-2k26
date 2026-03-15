class A
{
	void show()
	{
		System.out.println("I am A.");
	}
}
class B extends A
{
	void show()
	{	//super.show();
		System.out.println("I am B.");
	}
}
public class MethodOverriding
{
	public static void main(String x[])
	{
		B b = new B(); // we call child class here so this is method overriding
		b.show();	// op: I am B.
	}
}