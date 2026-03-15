class P{
	private void show()// cannot be overriden
	{
		System.out.println("I am private P show() method");
	}
}
class Q extends P
{
	void show() //Note: this is not method overriding, so it will run. Bcz, its own mwthod of Q
	{
		//super.show(); //CT Error: show() private access in P cannot be inherited by Q
		System.out.println("I am Q show.");
	}
}
public class PrivateMethod
{
	public static void main(String x[])
	{
		new Q().show();
	}
}