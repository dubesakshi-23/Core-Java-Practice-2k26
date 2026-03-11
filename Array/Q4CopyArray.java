//Q4. Write a java program to copy one array to another array.

public class Q4CopyArray{
	public static void main(String x[])
	{
		int a[]={1,2,3,4,5,6};
		int b[] = new int[a.length];   // allocate memory
		
		for(int i=0;i<a.length;i++)
		{
			b[i]=a[i]; //coping
		}
		for(int i=0;i<b.length;i++)
		{
			System.out.print(b[i]+" ");
		}
	}
}