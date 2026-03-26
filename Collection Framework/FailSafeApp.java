import java.util.*;
import java.util.concurrent.*;
public class FailSafeApp{
	public static void main(String x[]){
		Vector v = new Vector();
		v.add(20);
		v.add(30);
		v.add(40);
		
		ListIterator li = v.listIterator();
		System.out.println("Before "+v);
		while(li.hasNext())
		{
			Object obj = li.next();
			int val = (int)obj * 10;
			li.set(val);
		}
		System.out.println("After "+v);
	}
} 

/* op:
Before [20, 30, 40]
After [200, 300, 400]
*/