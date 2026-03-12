/*2. Implement a Calculator
Create a class Calculator with methods add, subtract, multiply, and divide for two numbers. 
Call them from the main method and print results.
Explanation: Teaches basic arithmetic operations using methods.
*/
public class Q2Calculator{
	static int add(int a,int b)
	{
		return a+b;
	}
	static int sub(int a,int b)
	{
		return a-b;
	}
	static int mul(int a,int b)
	{
		return a*b;
	}
	static int div(int a,int b)
	{
		return a/b;
	}
	public static void main(String x[])
	{
		//Q2Calculator c = new Q2Calculator();  java allow to call static methods using object ref. but they r treated as classname.method(). so not used.
		//System.out.print(c.add(2,3));
		int res;
		res = Q2Calculator.add(2,3);
		System.out.println("Add:"+res);
		
		res = Q2Calculator.sub(5,2);
		System.out.println("Sub:"+res);
		
		res = Q2Calculator.mul(4,7);
		System.out.println("Mul:"+res);
		
		res = Q2Calculator.div(10,2);
		System.out.println("Div:"+res);
	}
}