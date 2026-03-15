class Demo
{	int a=3,b=5;
	public  void add(int x,int y)
	{
		System.out.println("Addition : "+(x+y)); //10
		System.out.println("Addition : "+(a+b)); //8
		System.out.println("Addition : "+a+b); //35
	}
}
public class MethodOverloading
{
	public static void main(String x[])
	{
		new Demo().add(4,6);
		float res = add(2.4f,6.5f); //8.9
		System.out.println("Add : "+res);
	}
	
	public static float add(float x,float y)
	{
		return x + y;
	}
}