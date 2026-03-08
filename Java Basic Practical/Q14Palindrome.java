//Q14. Write a java program to check whether number is palindrome or not.
//  num == rev => palindrome

public class Q14Palindrome
{
	public static void main(String x[])
	{
		int n = 1221;
		int temp,rev = 0,rem;
		
		temp = n;
		while(n != 0)
		{
			rem = n%10;
			rev = rev*10+rem;
			n /= 10;
		}
		if(temp == rev)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not");
		}
	}
}