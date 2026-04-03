import java.util.*;
public class VectConstructor{
	public static void main(String x[])
	{
		Vector v = new Vector();
		v.add('a');
		v.add('b');
		v.add('c');
		
		Vector v1 = new Vector(v);
		System.out.println(v1.get(2));
	}
}