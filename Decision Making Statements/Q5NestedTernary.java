//Q5. Given a score out of 100, print Excellent (≥90), Good (≥75), Average (≥50), Poor (< 50) — using nested ternary operators.

import java.util.*;
public class Q5NestedTernary
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int score;
		System.out.println("enter score: ");
		score = sc.nextInt();
		
		String chk = (score<0 || score>100)?"Invalid Score" : 
		(score>=90)?"Excellent" : 
		(score>=75)?"Good" : 
		(score>=50)?"Average" : "Poor";
		
		System.out.println(chk);
	}
}