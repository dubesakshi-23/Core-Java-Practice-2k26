/*Q7.Count Even and Odd Numbers
Class: ArrayEvenOdd
Functions:
void inputArray(int arr[])
int countEven()
int countOdd()
Logic: Use % 2 == 0 check.
*/
import java.util.*;
class ArrayEvenOdd
{
	void inputArray(int arr[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter elements in array:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i] = sc.nextInt();
		}
	}
	int countEven(int arr[])
	{	int evencnt=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2 == 0)
			{
				evencnt++;
			}
		}
		return evencnt;
	}
	int countOdd(int arr[])
	{
		int oddcnt=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2 != 0)
			{
				oddcnt++;
			}
		}
		return oddcnt;
	}
}
public class Q7ArrEvenOdd
{
	public static void main(String x[])
	{
		ArrayEvenOdd ae = new ArrayEvenOdd();
		Scanner sc = new Scanner(System.in);
		System.out.println("how many elements:");
		int n = sc.nextInt();
		int a[] = new int[n];
		
		ae.inputArray(a);
		int res = ae.countEven(a);
		System.out.println("Even Count: "+res);
		
		res = ae.countOdd(a);
		System.out.println("Odd Count: "+res);
	}
}