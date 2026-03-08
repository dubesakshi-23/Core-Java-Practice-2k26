//Q5. Write a java program to Check Number Is Armstrong Number or Not.

import java.util.*;
public class Q5Armstrong
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.println("enter no:"); //153
		n = sc.nextInt();
		
		int temp = n; 
		int cnt=0,sum=0;
		
		while(n!=0)
		{
			cnt++; //1 2 3
			n /= 10;
		}
		int restoreCnt = cnt;
		n = temp;
		while(n!=0)
		{
			int rem = n%10; //3
			int p=1;
			
			while(cnt!=0)		//sum += Math.pow(rem, cnt);
			{
				p *= rem;
				cnt--;
			}
			cnt = restoreCnt;
			sum += p;
			n /= 10;
		}
		String chk = (sum == temp)? temp+" is Armstrong.":"Not.";
		System.out.println(chk);
	}
	
}