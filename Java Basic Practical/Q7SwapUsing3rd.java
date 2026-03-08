//Q7.  Write a java program swap two number using third variable.

public class Q7SwapUsing3rd
{
	public static void main(String x[])
	{
		int a,b,c;
		
		a = Integer.parseInt(x[0]);
		b = Integer.parseInt(x[1]);
		
		System.out.println("Before Swapping: a = "+a+" & b = "+b);
		
		c = a;
		a = b;
		b = c;
		
		System.out.println("After Swapping: a = "+a+" & b = "+b);
	}
}