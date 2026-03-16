final class A // not inherited : because it is immutable(not changeable)
{
	void show(){
		System.out.println("I am A show()");
	}
}
/*class B extends A //CT Error
{
	void show(){
		System.out.println("I am B show()");
	}
}*/
public class FinalClassEx
{
	public static void main(String x[])
	{
		A a = new A();
		a.show(); //accessible
	}
}