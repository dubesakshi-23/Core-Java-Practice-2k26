/*Q7. Write a menu-driven program in java using switch case.
           	1.Check Number is positive , negative or zero.
           	2.Check Number is even or odd.
           	3.find the max number using 2 numbers.
*/

import java.util.*;
public class Q7MenuApp
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int ch,n,a,b;
		
		do{
			System.out.println("=======================\nWhat you want to check?..\n");
			System.out.println("1.Check Number is positive , negative or zero.");
			System.out.println("2.Check Number is even or odd.");
			System.out.println("3.find the max number using 2 numbers.");
			System.out.println("4.Nothing..");
			
			System.out.println("\nenter ur choice:");
			ch = sc.nextInt();
			
			switch(ch)
			{
				case 1: System.out.print("Enter number: ");
						n = sc.nextInt();
						chkPNZero(n);
						break;
				case 2: System.out.print("Enter number: ");
						n = sc.nextInt();
						chkEvenOdd(n);
						break;
				case 3: System.out.print("Enter two numbers: ");
						a = sc.nextInt();	
						b = sc.nextInt();
						max(a,b);
						break;
				case 4: System.out.println("Thank You...");	
						break;
				default : System.out.println("Please select correct option..");		
			}
		}while(ch!=4);
	}
	public static void chkPNZero(int n)
	{
		String chk = (n>0)?"Positive":(n<0)?"Negative":"Zero";
		System.out.println(chk);
	}
	public static void chkEvenOdd(int n)
	{
		String chk = (n%2 == 0)?"Even":"Odd";
		System.out.println(chk);
	}
	public static void max(int a,int b)
	{
		String chk = (a>b)?a+" is Max":b+" is Max";
		System.out.println(chk);
	}
}	