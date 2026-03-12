/*4. Find Factorial of a Number
Create a class FactorialCalculator with a method findFactorial to compute the factorial of a number.
Explanation: Focuses on iterative or recursive logic.
*/
public class Q4FactCalculator
{
	int findFactorial(int val)
	{
		int f=1;
		for(int i=1;i<=val;i++)
		{
			f *= i;
		}
		return f;
	}
	public static void main(String x[])
	{
		int res = new Q4FactCalculator().findFactorial(5);
		System.out.println("Factorial of : "+res);
	}
}