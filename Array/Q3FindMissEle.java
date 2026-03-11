/*
Q3. Write a java program to find missing value in array.
Input : 1 4 6 7 11 15
Output : 2 3 5 8 9 10 12 13 14

How many elements you want to enter:
6
enter elements in array:
1
4
6
7
11
15
Displaying Array elements:
1 4 6 7 11 15
Max = 15
Min = 1
2 3 5 8 9 10 12 13 14

*/

public class Q3FindMissEle{
	public static void main(String x[])
	{
		int a[]={1,4,6,7,11,15};
		
		System.out.println("\nArray eles:");
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+"\t");
		}
		
		int min = a[0], max = a[0];
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min)
			{
				min = a[i];
			}
		}
		System.out.println("\nMin: "+min);
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max = a[i];
			}
		}
		System.out.println("Max: "+max);
		
		//missing value logic
		System.out.println("Missing values:");
		
		int ind = 0;
		while(min < max)
		{
			if(min == a[ind])
			{
				ind++;	min++;
			}
			else if(min < a[ind])
			{
				System.out.print(min+"\t");
				min++;
			}
		}
	}
}