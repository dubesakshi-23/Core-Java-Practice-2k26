//Q3. Write a Java program to check whether a year is a leap year or not.

public class Q3ChkLeapYear
{
	public static void main(String x[])
	{
		int year;
		year = Integer.parseInt(x[0]);
		
		if((year%4 == 0 && year%100 != 0)||(year%400 == 0))
		{
			System.out.println("Leap Year");//2000,2024
		}
		else{
			System.out.println("Not Leap");//2025
		}
	}
}