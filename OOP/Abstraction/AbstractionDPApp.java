abstract class Value
{
	Value()
	{
		super(); //Object constructor get called
	}
	int a,b;
	void setValue(int x,int y)
	{
		a = x;
		b = y;
	}
	abstract int getResult(String type); //declare
}
class Add extends Value
{
	int getResult(String type) //implementation
	{
		return a + b;
	}
}
class Mul extends Value
{
	int getResult(String type)
	{
		return a * b;
	}
}
public class AbstractionDPApp
{
	public static void main(String x[])
	{
		Value v = new Add(); //Upcasting
		v.setValue(10,20);
		
		String type = "Add";
		int res = v.getResult(type);
		System.out.println(System.identityHashCode(v)+"\t"+type+"\t"+res);
		
		v = new Mul();
		v.setValue(2,4);
		
		type = "Mul";
		res = v.getResult(type);
		System.out.println(System.identityHashCode(v)+"\t"+type+"\t"+res);
	}
}