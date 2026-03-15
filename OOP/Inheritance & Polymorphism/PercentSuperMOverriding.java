class Percentage
{
	int sum=0,per;
	int getPer(int a[])		//best of 6
	{
		for(int i=0; i<a.length; i++)
		{
			sum += a[i];
		}
		per = sum/a.length;
		return per;
	}
}
class Eight extends Percentage
{
	int getEightPer(int a[])
	{
		return getPer(a);
	}
}
class Nine extends Percentage
{
	int getNinePer(int a[])
	{
		return getPer(a);
	}
}
class Ten extends Percentage
{
	int year;
	void askAddmissionYear(int year)
	{
		this.year = year;
	}
	
	int getPer(int a[])					// best of 5 ///method overriding
	{
		if(year >= 2015)
		{
			for(int i=0;i<a.length;i++)	// this sorts best 5 sub marks
			{
				for(int j=i+1;j<a.length;j++)
				{
					if(a[i]<a[j])
					{
						int temp = a[i];
						a[i] = a[j];
						a[j] = temp;
					}
				}
			}
			for(int i=0;i<(a.length-1);i++)
			{
				sum += a[i];
			}
			per = sum/(a.length-1);
		}
		else
		{
			super.getPer(a);
		}
		return per;
	}//getPer()
}
public class PercentSuperMOverriding
{
	public static void main(String x[])
	{
		int a[] = new int[]{70,60,80,60,80,70};
		
		Eight e = new Eight();
		int res = e.getEightPer(a);
		System.out.println("Eight Percentage: "+res);
		
		Nine n = new Nine();
		res = n.getNinePer(a);
		System.out.println("Nine Percentage: "+res);
		
		Ten t = new Ten();
		t.askAddmissionYear(2016);
		res = t.getPer(a);
		System.out.println("Ten Percentage(best of 5): "+res);
	}
}