//Q1. Write a java program to search an element in an array , its element found or not.

import java.util.*;
public class Q1SearchEle
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		
		int i;
		int a[] = new int[5];
		System.out.println("enter 5 elements in array:");
		
		for(i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		//search logics
		
		int skey;
		System.out.println("enter element to search in array:");
		skey = sc.nextInt(); //30
		
		boolean flag = false;
		
		for(i=0;i<a.length;i++)
		{
			if(skey==a[i])
			{
				flag = true;
				break;
			}
		}
		if(flag)
		{
			System.out.println("element "+skey+" found at position "+i);
		}
		else{
			System.out.println("element not found.");
		}
	}
}