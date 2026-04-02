import java.util.*;

public class MethodReturnCollection
{
	public static ArrayList getList(){
		ArrayList list = new ArrayList();
		System.out.println(System.identityHashCode(list));
		
		list.add("Sakshi");
		list.add("dipti");
		list.add("dishu");
		list.add(10);
		list.add('s');
		return list;
	}
	public static void main(String x[]){
		List l = MethodReturnCollection.getList();
		System.out.println(l);
		System.out.println(System.identityHashCode(l));
	}
}