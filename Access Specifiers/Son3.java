//protected access in pack2

package pack2;
import pack1.Father;

class Son3 extends Father
{
	public static void main(String x[])
	{
		Son3 s = new Son3();
		System.out.println(s.house); //accessible
	}
}
