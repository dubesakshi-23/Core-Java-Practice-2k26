//Q2. Write a java program to display the reverse array.(using 2-Pointer)

import java.util.*;
public class Q2ReverseArray
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many elements:");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		System.out.println("enter 5 elements in array:");
		
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Before Reverse:");
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]+" ");
		}
		
		for(int i=0,j=a.length-1;i<=n/2;i++,j--)
		{
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
		}
		System.out.println("After Reverse:");
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]+" ");
		}
	}
}	