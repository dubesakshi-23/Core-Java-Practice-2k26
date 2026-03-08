/* Q10. Write a Java program to convert seconds to hours, minutes and seconds. 
	1hrs=3600sec
    1min=60sec
*/

import java.util.Scanner;
public class Q10Clock
{
	public static void main(String x[])
	{
		int sec,min,hrs;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter seconds:");
		sec = sc.nextInt();
		
		hrs = sec/3600; //(3672/3600)= quotient => 1hrs
		min = (sec%3600)/60 //(3672%3600)= remainder => 72/60 = 1min
		sec = sec%60; // (3672%60) = remainder => 12sec
		
		System.out.println(hrs+"hrs : "+min+"min : "+sec+"sec");//o/p=> 1 : 1 : 12
	}
}