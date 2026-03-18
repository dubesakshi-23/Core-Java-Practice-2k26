abstract class A
{
	abstract void show();
}
public class AnonymousInnerClass
{
	public static void main(String x[])
	{
		A a = new A(){ // called as returning obj
			public void show() /// overriden method
			{
				System.out.println("I am show() in Anonymous class ");
			}
		};
		a.show();
	}
}