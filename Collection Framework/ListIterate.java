import java.util.*;
public class ListIterate{
	public static void main(String x[]){
		ArrayList al = new ArrayList();
		al.add(10);
		al.add(20);
		
		ListIterator li = al.listIterator();
		while(li.hasNext())
		{
			Object ob = li.next();
			System.out.println(ob);
		}
		al.remove(1);	//index
		ListIterator l = al.listIterator(al.size());
		while(l.hasPrevious())
		{
			Object ob = l.previous();
			System.out.println(ob);
		}
	}
}