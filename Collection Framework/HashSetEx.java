import java.util.*;
public class HashSetEx{
	public static void main(String x[]){
		HashSet hs = new HashSet();
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(20);
		
		System.out.println("HashSet: "+hs); //uses toString() to print Collection 
		for(Object obj:hs)
		{
			System.out.println(obj);
		}
	}
}