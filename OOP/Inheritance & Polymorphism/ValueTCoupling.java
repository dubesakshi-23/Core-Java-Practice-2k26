//Tight Coupling example2

class Value
{
	int x,y;
	void setValue(int x,int y)
	{
		this.x = x;
		this.y = y;
	}
}
class Add extends Value
{
	int getResult()
	{
		return x + y;
	}
}
class Mul extends Value
{
	int getResult()
	{
		return x * y;
	}
}
class Calculator
{
	void performOperation(Add a)
	{
		int res = a.getResult();
		System.out.println("Addition is "+res);
	}
}
public class ValueTCoupling
{
	public static void main(String x[])
	{
		Calculator c = new Calculator();
		Add a = new Add();
		a.setValue(10,20);
		c.performOperation(a); //this will run =>bcz of tight coupling
		
		/*Mul m = new Mul();
		m.setValue(3,5);
		c.performOperation(m);*/  //this will give compile error as we pass only add reference to method
	}	
}