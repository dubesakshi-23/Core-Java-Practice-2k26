/*5. Check for Prime Numbers
Create a class PrimeChecker with a method isPrime to check if a number is prime.
Explanation: Introduces number theory logic.
*/
import java.util.*;
public class Q5PrimeChecker{
	boolean isPrime(int n)
	{	int i=1,cnt=0;
		while(i<=n)
		{
			if(n%i==0)
				cnt++;
			i++;
		}
		return cnt==2;
	}
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number:");
		int m = sc.nextInt();
		Q5PrimeChecker p = new Q5PrimeChecker();
		boolean res = p.isPrime(m);
		System.out.println(res?"Prime":"Not Prime");
	}
}