class Test
{
	Test()
	{
		this(23);
		System.out.println("I am default constructor.");
	}
	Test(int a)
	{
		this(4.5f);
		System.out.println("I am integer constructor: "+a);
	}
	Test(float b)
	{
		this("Music");
		System.out.println("I am float constructor: "+b);
	}
	Test(String b)
	{
		System.out.println("I am String constructor: "+b);
	}
}
public class ThisConstructor{
	public static void main(String x[])
	{
		Test t = new Test();
	}
}
/*  LIFO
I am String constructor: Music
I am float constructor: 4.5
I am integer constructor: 23
I am default constructor.
*/