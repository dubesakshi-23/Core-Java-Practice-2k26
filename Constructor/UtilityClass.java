class Math
{
	private Math() //indicates pure utility class
	{
	
	}
	
	public static int add(int a,int b)//utility class methods
	{
		return a+b;
	}
	public static int mul(int a,int b)
	{
		return a*b;
	}
}
public class UtilityClass
{
	public static void main(String x[])
	{
		int res;
		res = Math.add(2,4);
		System.out.println("Add of two: "+res);
		res = Math.mul(2,4);
		System.out.println("Mul of two: "+res);
	}
}