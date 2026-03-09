//private access modifier

package amprivate;
public class PrivateAM
{
	private int a = 10;
	public void show()
	{
		System.out.println("I am P show: "+a);
	}
	
}
/*public class PrivateAM{
	public static void main(String x[])
	{
		P p = new P();
		//System.out.println(p.a);  error
		//p.show(); accessible within same package only as it is default
	}
}*/