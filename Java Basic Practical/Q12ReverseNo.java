/*Q12. Write a Java program to reverse a number using loop.
	Input a number: 123 
	Reverse number: 321
*/
public class Q12ReverseNo
{
	public static void main(String x[])
	{
		int n = Integer.parseInt(x[0]);
		int rev = 0,rem;
		
		while(n != 0)
		{
			rem = n % 10;
			rev = rev * 10 + rem;
			n /= 10;
		}
		System.out.println("Reverse no: "+rev);
	}
}