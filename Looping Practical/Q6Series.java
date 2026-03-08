/* Q6. Write a java program to display following series :
           	2   729   4   512   6   343   8   216   10   125   12   64   14   27   16   8   18   1 	
*/
public class Q6Series
{
	public static void main(String x[])
	{
		for(int i=1,a=9;i<=9;i++)
		{
			System.out.print(2*i+"  "+(a*a*a)+"  ");
			a--;
		}
	}
}