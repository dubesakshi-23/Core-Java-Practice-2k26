/*Q13. Write a java program to check whether number is neon or not.
	Input : 9
	Output : Neon Number Explanation: square is 9*9 = 81 and sum of the digits of the square is 9.
*/
public class Q13NeonNo
{
	public static void main(String x[])
	{
		int n = 9, rem, sum = 0;
		int sq = n * n;
		
		while(sq != 0)
		{
			rem = sq%10;
			sum += rem;
			sq /= 10;
		}
		String chk = (n == sum) ? n+" is Neon." : "Not"; //ternary operator
		System.out.println(chk);
	}
}