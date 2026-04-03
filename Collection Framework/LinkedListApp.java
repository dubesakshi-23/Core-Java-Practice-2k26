import java.util.*;
public class LinkedListApp{
	public static void main(String x[]){
		LinkedList list = new LinkedList();
		list.add(10);
		list.add(20);
		list.addFirst(30);
		list.addLast(40);
		list.removeFirst();
		list.add(45);
		list.removeLast();
		list.set(2,25);
		
		for(Object obj : list){
			System.out.println(obj);
		}
	}
}