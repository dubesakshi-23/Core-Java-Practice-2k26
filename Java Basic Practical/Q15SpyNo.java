/*Q15. Write a java program to Check Number Is Spy Number or Not.
	Example :
		A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.
			 Input : 1412
			 Output : Spy Number 

	Explanation :
		sum = (1 + 4 + 1 + 2) = 8
		product = (1 * 4 * 1 * 2) = 8
		since, sum == product == 8
*/
public class Q15SpyNo
{
	public static void main(String x[])
	{
		int n = 1412;
		int rem,sum = 0,prod = 1;
		
		while(n != 0)
		{
			rem = n % 10;
			sum += rem;
			prod *= rem;
			n /= 10;
		}
		String chk = (sum == prod)? "Spy.." : "Not Spy..";
		System.out.println(chk);
	}
}