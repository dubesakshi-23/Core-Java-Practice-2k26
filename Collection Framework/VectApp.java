import java.util.*;
public class VectApp{
	public static void main(String x[])
	{
		Vector v = new Vector();
		v.add(20);
		v.add(30);
		v.add(40);
		
		/*for(Object obj : v)
		{
			System.out.println(obj);
			if((int)obj == 20){ //FailFast 
				v.add(10); //gives CurrentModificationException
			}
		}*/
		
		Iterator i = v.iterator();
		while(i.hasNext())
		{
			Integer val = (Integer)i.next();
			System.out.println("val : "+val);
			v.add(1000); //CurrentModificationException
		}
	}
}