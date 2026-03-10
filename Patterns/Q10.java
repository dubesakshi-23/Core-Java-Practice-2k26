/*
	1
	1 2
	1   3
	1     4
	1 2 3 4 5
*/

public class Q10{
	public static void main(String x[])
	{
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				if(j==1 || i==5 || i==j)
				{
					System.out.print(j+" ");
				}
				else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}