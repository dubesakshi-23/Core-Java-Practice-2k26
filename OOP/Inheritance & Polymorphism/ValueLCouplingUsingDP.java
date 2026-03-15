//Loose Coupling example

class Value 
{
	int a,b;
	void setValue(int x,int y)
	{
		this.a = x;
		this.b = y;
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
	int getResult()
	{
		return a * b;
	}
}
class Sub extends Value
{
	int getResult()
	{
		return a - b;
	}
}
class Calculator
{
	void performOperation(Value v,String type)//instead of perform overloading which not a good approach for multiple methods,we pass Parents ref to the method
	{
		int res = v.getResult();
		System.out.println(type+"\t"+res);
	}
}
public class ValueLCouplingUsingDP
{
	public static void main(String x[])
	{
		Calculator c = new Calculator();
		Value v = new Add(); //upcasting
		v.setValue(12,4);
		c.performOperation(v,"Addition");
		
		v = new Mul();
		v.setValue(4,5);
		c.performOperation(v,"Multiplication");
		
		v = new Sub();
		v.setValue(5,7);
		c.performOperation(v,"Subtraction");
	}
}