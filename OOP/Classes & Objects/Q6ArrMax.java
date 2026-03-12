/*Q6. Find Maximum Element in Array
Class: ArrayMax
Functions:
void inputArray(int arr[]) → take array input
int findMax() → display maximum element
int findMin() → display minimum element
Logic: Loop through array, compare each element, store max.
*/
import java.util.Scanner;
class ArrayMax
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
	
	int findMax(int arr[])
	{
		int max=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max = arr[i];
			}
		}
		return max;
	}
	
	int findMin(int arr[])
	{
		int min=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				min = arr[i];
			}
		}
		return min;
	}
}
public class Q6ArrMax
{
	public static void main(String x[])
	{
		ArrayMax am = new ArrayMax();
		Scanner sc = new Scanner(System.in);
		System.out.println("how many elements:");
		int n = sc.nextInt();
		int a[] = new int[n];
		am.inputArray(a);
		
		int res = am.findMax(a);
		System.out.println("Max: "+res);
		res = am.findMin(a);
		System.out.println("Min: "+res);
	}
}