import java.util.*;
public class TreeSetEx{
	public static void main(String x[]){
		TreeSet ts = new TreeSet();
		ts.add(50);
		ts.add(20);
		ts.add(70);
		ts.add(40);
		ts.add(20);
		System.out.println("Elements in ascending:");
		for(Object obj:ts)
		{
			System.out.print(obj+"\t");
		}
		System.out.println("\nElements in descending:");
		NavigableSet ns = ts.descendingSet(); //interface ref. 
		for(Object obj:ns)
		{
			System.out.print(obj+"\t");
		}
	}
}