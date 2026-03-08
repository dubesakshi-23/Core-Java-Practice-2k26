//Q4. Write a java program to print a multiplication table of 1 to n numbers.

import java.util.*;
public class Q4PrintTables
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int lim,n;
		
		System.out.println("How many tables u want to print:");
		lim = sc.nextInt();
		
		n = 1;
		
		while(n<=lim)
		{
			System.out.println("\nTable of "+n+"\n---------------------");
			for(int i=1;i<=10;i++)
			{
				int tab = n * i;
				System.out.println(n+" * "+i+" = "+tab);
			}
			n++;
		}
	}
}