//Q1. Write a Java program to check whether a number is even or odd.

public class Q1ChkEvenOdd
{
	public static void main(String x[])
	{
		int n = Integer.parseInt(x[0]);
		
		if(n % 2 == 0)
		{
			System.out.println("Even");
		}
		else
		{
			System.out.println("Odd");
		}
	}
}