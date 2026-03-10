/*

	*                 *
	* *             * *
	* * *         * * *
	* * * *     * * * *
	* * * * * * * * * *
	* * * * * * * * * *
	* * * *     * * * *
	* * *         * * *
	* *             * *
	*                 *

*/
public class Q7
{
	public static void main(String x[])
	{
		int i,j;
		for(i=1;i<=10;i++)
		{
			for(j=1;j<=10;j++)
			{	
				if((i<=5 && (i>=j || j>=11-i)) || (i>5 && (j<=11-i || j>=0+i)))
				{
					System.out.print("*"+" ");
				}
				/*else if(i>5 && j<=11-i)
				{
					System.out.print("*");
				}
				else if(i<=5 && j>=11-i)
				{
					System.out.print("*");
				}
				else if(i>5 && j>=0+i)
				{
					System.out.print("*");
				}*/
				else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}