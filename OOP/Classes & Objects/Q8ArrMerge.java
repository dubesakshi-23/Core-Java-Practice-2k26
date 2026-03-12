/*Q8. Merge Two Arrays
Class: ArrayMerge
Functions:
void inputArray(int arr1[], int arr2[])
int[] mergeArrays()
Logic: Create new array of size arr1.length + arr2.length and copy both arrays into it.
*/
import java.util.*;
class ArrayMerge
{
	int a1[],a2[];
	void inputArray(int arr1[], int arr2[])
	{
		a1 = arr1;
		a2 = arr2;
	}
	
	int[] mergeArrays()
	{
		int c[] = new int[a1.length + a2.length];
		
		for(int i=0,j=a1.length;i<a1.length;i++,j++)
		{
			c[i]=a1[i];
			if(i<a2.length) //0<4 = t
			c[j]=a2[i];		//c[5]=a2[0] = 60;
		}
		System.out.println("After Merging:");
		for(int i=0;i<c.length;i++)
		{
			System.out.print(c[i]+" ");
		}
		return c;
	}
}
public class Q8ArrMerge
{
	public static void main(String x[])
	{
		ArrayMerge am = new ArrayMerge();
		int a[] = {10,20,30,40,78};
		int b[] = {60,50,30,54};
		am.inputArray(a,b);
		am.mergeArrays();
	}
}