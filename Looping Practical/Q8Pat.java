/*Q8.	1	2	3	4
		5	6	7	8
		8	7	6	5
		4	3	2	1
*/
public class Q8Pat{
	public static void main(String x[])
	{
		for(int i=1,a=1;i<=4;i++)
		{
			if(i<=2)
			{
				for(int j=1;j<=4;j++)
				{
					System.out.print(a++ + " ");//9
				}
			}
			else
			{
				--a; //8 //4
				for(int j=1;j<=4;j++)
				{
					System.out.print(a-- + " ");//i=3 : 8 7 6 5  //i=4 : 4 3 2 1
				}
				a++; //4+1=5
			}
			System.out.println();
		}
	}
}