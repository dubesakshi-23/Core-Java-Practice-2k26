/*
	1
	1 2
	1 2 3
	1 2 3 4
	1 2 3 4 5
	
	1 2 3 4 5
	1 2 3 4
	1 2 3
	1 2
	1	
*/
public class Q9{
	public static void main(String x[])
	{
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(i>=j)
				{
					System.out.print(j+" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		
		for(int i=1;i<=5;i++)
		{	int u=0;
			for(int j=1;j<=5;j++)
			{
				if(i<=j)
				{
					System.out.print(++u +" ");
				}
			}
			System.out.println();
		}
	}
}