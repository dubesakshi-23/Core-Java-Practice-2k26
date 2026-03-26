import java.util.*;

public class Demo{
public static void main(String x[]){
ArrayList al = new ArrayList();
al.add(10);
al.add(20);
al.add("sakshi");
System.out.println(al.get(1));
System.out.println(al.size());
System.out.println(al.contains(20));
System.out.println(al.remove(2));
System.out.println(al.isEmpty());
System.out.println(al.size());

Iterator i = al.iterator();
while(i.hasNext())
{
	Object obj = i.next();
	System.out.println(obj);
}

}
}	