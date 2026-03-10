/*

	1
	1 2 1
	1 2 3 2 1
	1 2 3 4 3 2 1
	1 2 3 4 5 4 3 2 1
	
	1 2 3 4 5 4 3 2 1
	1 2 3 4 3 2 1
	1 2 3 2 1
	1 2 1
	1
*/
public class Q8
{
	public static void main(String x[])
	{
		int temp = 1;
		for(int i=0;i<5;i++)
		{
			int c=1;
			for(int j=1;j<=temp;j++)
			{
				if(i>=j)
				{
					System.out.print(c++ +" ");
				}
				else{
					System.out.print(c-- +" ");
				}
			}
			System.out.println();
			temp+=2;
		}
		
		System.out.println();
		
		/*int temp1 = 9;
		for(int i=1;i<=5;i++)
		{
			int c=1;
			for(int j=1;j<=temp1;j++)
			{
				if(j <= temp1/2 + 1)
				{
					System.out.print(c++ + " ");//6
				}
				else
				{
					c -= 2;//4 
					System.out.print(c-- +" ");//4
				}
			}
			System.out.println();
			temp1 -= 2; 
		}	*/
			
			int temp1 = 5;

			for(int i=temp1;i>=1;i--)
			{
				int c=1;

				// increasing
				for(int j=1;j<=i;j++)
				{
					System.out.print(c++ + " ");
				}

				// decreasing
				c = i-1;
				for(int j=1;j<i;j++)
				{
					System.out.print(c-- + " ");
				}

				System.out.println();
			}
	}
}