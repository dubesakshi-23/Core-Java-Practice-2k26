//WAP to check or compare two strings equal or not without using compareTo().

import java.util.*;
public class ChkStringsEqual{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter two Strings:");
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();
		if(s1.length() != s2.length())
		{
			System.out.println("Strings are not equal.");
		}
		else{
			int result=0;
			for(int i=0;i<s1.length();i++)
			{
				result = s1.charAt(i)-s2.charAt(i);
				if(result != 0){
					break;
				}
			}
			String msg = (result==0) ? "Strings are equal." : "Strings are not equal.";
			System.out.println(msg);
		}
	}
}