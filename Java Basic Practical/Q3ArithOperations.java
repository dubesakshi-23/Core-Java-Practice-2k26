//Q3. Write a java program to enter two numbers and perform all arithmetic operations.
public class Q3ArithOperations
{
	public static void main(String x[])
	{
		int a = Integer.parseInt(x[0]); //this is command line argument
		int b = Integer.parseInt(x[1]);

		System.out.printf("Addition = %d\n",a+b);
		System.out.printf("Subtraction = %d\n",a-b);
		System.out.printf("Multiplication = %d\n",a*b);
		System.out.printf("Division = %d\n",a/b);
	}
}