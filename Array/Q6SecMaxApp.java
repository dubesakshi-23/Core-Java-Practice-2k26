/*Q6. Write a java program to give an array, find the second largest element.

Input : 10 30 50 20 40
Output : 40

*/

import java.util.*;
public class Q6SecMaxApp
{  public static void main(String x[])
   {   Scanner sc  = new Scanner(System.in);
       int a[]=new int[5];
	   System.out.println("Enter values in array");
	   for(int i=0; i<a.length; i++)
	   { 
			a[i]=sc.nextInt();
	   }
	   int smax=Integer.MIN_VALUE; //It is a constant in Java that stores the smallest possible value of int.
								//Integer.MIN_VALUE is used as a sentinel value (a placeholder) to indicate “no second max assigned yet”.
		
		//System.out.println("MIN_VALUE : "+smax);	//MAX_VALUE : 2147483647					
	   int max=a[0];
	   for(int i=0; i<a.length; i++)
	   {
	       if(a[i]>max)
		   {  smax=max;
	          max=a[i];
		   }
		   else if(a[i]>smax && a[i]!=max) 
		   { smax=a[i];
		   }
	   }
	   if(smax!=Integer.MAX_VALUE)
	   {
	       System.out.println("Second Max value is  "+smax);
	   }
	   else{
		    System.out.println("There is no second max value");
	   }   
   }
}
