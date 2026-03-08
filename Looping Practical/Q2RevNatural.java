//Q2. Write a java program to print all natural numbers in reverse (from n to 1). using a while loop.

import java.util.*;
public class Q2RevNatural
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("enter how many natural nos u want to print:");
		n = sc.nextInt();
		
		while(n!=0)
		{
			System.out.println(n);
			n--;
		}
	}
}