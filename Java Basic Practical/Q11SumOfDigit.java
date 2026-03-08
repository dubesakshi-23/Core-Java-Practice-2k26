/*Q11. Write a Java program and compute the sum of an integer's digits.
	Input : 123
	Output : 6
*/
import java.util.*;
public class Q11SumOfDigit
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n,rem;
		System.out.println("enter digit:");
		n = sc.nextInt();
		
		int sum = 0;
		while(n != 0)
		{
			rem = n%10;
			sum += rem;
			n /= 10;
		}
		System.out.println("Sum of digits = "+sum);
	}
}