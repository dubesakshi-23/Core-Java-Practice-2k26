import java.util.*;
import java.util.concurrent.*;
public class FailSApp{
	public static void main(String x[]){
		//This collection is thread-safe
		//It follows fail-safe behavior
		//It creates a separate copy while iterating
		CopyOnWriteArrayList  c = new CopyOnWriteArrayList();
		c.add(20);
		c.add(30);
		c.add(40);
		System.out.println("Before "+c);
		
		ListIterator li = c.listIterator();
		while(li.hasNext())
		{
			Object obj = li.next();
			int val = (int)obj * 10;
			li.set(val);
		}
		System.out.println("After "+c);
		
	}
} 

