//Q4. Write a java program to input any alphabet and check whether it is vowel or consonant.

import java.util.Scanner;
public class Q4VowelConsonant
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		char ch;
		System.out.println("enter an alphabet:");
		ch = sc.next().charAt(0);
		
		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
		{
			System.out.println(ch+" is Vowel");
		}
		else{
			System.out.println(ch+" is Consonant");
		}
	}
}