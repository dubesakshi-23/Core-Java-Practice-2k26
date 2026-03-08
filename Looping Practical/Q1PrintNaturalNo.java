//Q1. Write a java program to print all natural numbers from 1 to n. using while loop

import java.util.*;
public class Q1PrintNaturalNo
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n,i;
		System.out.println("enter how many natural nos u want to print:");
		n = sc.nextInt();
		
		i = 1;
		while(i<=n)
		{
			System.out.println(i);
			i++;
		}
	}
}