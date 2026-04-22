//Dynamic Polymorphism example

class Value
{
	int a,b;
	void setValue(int x,int y)
	{
		a = x;
		b = y;
	}
	int getResult()
	{
		return 0;
	}
}
class Add extends Value
{
	int getResult()
	{
		return a + b;
	}
}
class Mul extends Value
{
	//If child does not override the method,parent method is used. so op=> 0 (this no DP)
}
public class DynamicPolyApp
{
	public static void main(String x[])
	{
		Value v = new Add();	//memo add=> 5000
		v.setValue(4,6);
		int res = v.getResult();	
		System.out.println("Add : "+res);
		System.out.println("HAshcode : "+System.identityHashCode(v));	//453523494
		
		v = new Mul();	//memo add=> 5000
		v.setValue(3,4);
		res = v.getResult();
		System.out.println("Mul : "+res);
		System.out.println("HAshcode : "+System.identityHashCode(v));	//1052967153
	}
}