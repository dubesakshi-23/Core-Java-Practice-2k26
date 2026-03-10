/*
		*
	   * *
	  * * *
	 * * * *
	* * * * *
	
	* * * * *
	 * * * *
	  * * *
	   * *
		*
*/	

public class Q5{
	public static void main(String x[])
	{
		for(int i=1;i<=5;i++)
		{
			boolean flag = true;
			for(int j=1;j<=9;j++)
			{
				if(j>=6-i && j<=4+i && flag)
				{
					System.out.print("*");
					flag = false;
				}
				else{
					System.out.print(" ");
					flag = true;
				}
			}
			System.out.println();
		}
		
		System.out.println();
		
		for(int i=1;i<=5;i++)
		{
			boolean flag = true;
			for(int j=1;j<=9;j++)
			{
				if(i<=j && j<=10-i && flag)
				{
					System.out.print("*");
					flag = false;
				}
				else{
					System.out.print(" ");
					flag = true;
				}
			}
			System.out.println();
		}
	}
}