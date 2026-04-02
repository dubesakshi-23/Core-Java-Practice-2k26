import java.util.concurrent.*;
import java.util.*;

public class TestFailSafe {
    public static void main(String[] args) {
        CopyOnWriteArrayList list = new CopyOnWriteArrayList();
        list.add(10);
        list.add(20);

        Iterator it = list.iterator(); //iterator take copy

		System.out.println("Before modification: " + list); //10,20
		
        while(it.hasNext()) { //true[10,20] true[20] false[]
            Integer val = (Integer) it.next();//[10 20]=>snapshot/copy
			System.out.println("Iterator sees: " + val); //10 20
			
            list.add(30); // original=>[10,20,30]  copy=>[10,20]  original=>[10,20,30,30]
			System.out.println("Actual list now: " + list);//[10,20,30] [10, 20, 30, 30]
        }
    }
} 