/*
	*
	* * *
	* * * * *
	* * * * * * *
	
	* * * * * * *
	* * * * *
	* * *
	*
		
		  *
		* * *
	  * * * * *
	* * * * * * *

	* * * * * * *
	  * * * * *
		* * *
		  *
		  
	      *
		* *
	  * * *
	* * * *
	  * * *
		* *
		  *	  
		  	
	*
	* *
	* * *
	* * * *
	* * *
	* *
	*	  
*/
public class Q4{
	public static void main(String x[])
	{
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=7;j++)
			{
				if(j>=5-i && j<=3+i)
				{
					System.out.print("*"+" ");
				}
			}
			System.out.println();
		}
		
		System.out.println();
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=7;j++)
			{
				if(j>=i && j<=8-i)
				{
					System.out.print("*"+" ");
				}
			}
			System.out.println();
		}
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=7;j++)
			{
				if(j>=5-i && j<=3+i)
				{
					System.out.print("*"+" ");
				}
				else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		System.out.println();
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=7;j++)
			{
				if(j>=i && j<=8-i)
				{
					System.out.print("*"+" ");
				}
				else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		System.out.println();
		
		for(int i=1;i<=7;i++)
		{
			for(int j=1;j<=4;j++)
			{
				if((i<5 && j>=5-i) || (i>=5 && j>=i-3))
				{
					System.out.print("*"+" ");
				}
				else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
		System.out.println();
		
		for(int i=1;i<=7;i++)
		{
			for(int j=1;j<=4;j++)
			{
				if((i<5 && i>=j) || (i>=5 && j<=8-i))
				{
					System.out.print("*"+" ");
				}
				
			}
			System.out.println();
		}
	}
}