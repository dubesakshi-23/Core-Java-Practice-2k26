//Q8. Write a java program swap two number without using third variable. 

import java.util.Scanner;
public class Q8SwapTwo
{
	public static void main(String x[])
	{
		int a,b;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter two nos:");
		a = sc.nextInt(); //10
		b = sc.nextInt(); //20
		
		System.out.println("Before Swapping : a = "+a+" & b = "+b);
		
		a = a + b; //30
		b = a - b; //10
		a = a - b; //20
		
		System.out.println("After Swapping : a = "+a+" & b = "+b);
	}
}