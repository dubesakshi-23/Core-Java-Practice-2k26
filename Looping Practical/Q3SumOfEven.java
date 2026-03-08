//Q3. Write a java program to find the sum of all even numbers between 1 to n.

import java.util.*;
public class Q3SumOfEven
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int i,lim,sum;
		
		System.out.println("enter limit:");
		lim = sc.nextInt();
		
		i = 1; sum = 0;
		while(i<=lim)
		{
			if(i%2 == 0)
			{
				sum += i;
			}
			i++;
		}
		System.out.println("Sum: "+sum);
	}
}