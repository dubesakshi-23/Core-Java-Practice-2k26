//Q5. Write a java program to remove duplicated values from arrays.

public class Q5RemoveDuplicate{
	public static void main(String x[])
	{
		int a[] = {1,2,3,2,4,1};
		int size = a.length; //bcz array length is final we cannot change it.

		System.out.println("Array before removing duplicates:");
		for(int i=0;i<size;i++)
		{
			System.out.print(a[i]+" ");
		}

		for(int i=0;i<size;i++)
		{
			for(int j=i+1;j<size;j++)
			{
				if(a[i] == a[j])
				{
					a[j] = a[size-1]; // replace duplicate with last element
					size--;           // decrease valid size
					j--;              // recheck same index
				}
			}
		}

		System.out.println("\nArray after removing duplicates:");
		for(int i=0;i<size;i++)
		{
			System.out.print(a[i]+" "); //1 2 3 4 
		}
	}
}