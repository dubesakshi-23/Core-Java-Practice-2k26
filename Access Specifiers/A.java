//private access modifier

package ampri;
import amprivate.PrivateAM;

public class A{
	public static void main(String x[])
	{
		PrivateAM p = new PrivateAM();
		//System.out.println(p.a);  // error: a has private access in PrivateAM
		//p.show(); // error: show() is not public in PrivateAM;
		p.show(); //run bcz now show() is public
	}
}