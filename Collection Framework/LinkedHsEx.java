import java.util.*;
public class LinkedHsEx{
	public static void main(String x[]){
		LinkedHashSet hs = new LinkedHashSet();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(20);
		
		System.out.println("LinkedHashSet: "+hs); //uses toString() to print Collection 
		for(Object obj:hs)
		{
			System.out.println(obj);
		}
	}
}