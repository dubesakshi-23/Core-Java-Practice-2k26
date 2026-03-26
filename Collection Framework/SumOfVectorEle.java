//1. WAP to store 5 integer values in Collection or Vector and calculate its sum.
import java.util.*;
public class SumOfVectorEle{
	public static void main(String x[]){
		Vector v = new Vector();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(50);
		
		Iterator i = v.iterator();
		int sum = 0;
		while(i.hasNext())
		{
			Object obj = i.next(); //value return keli
			sum += (int) obj;	//type casting kel bcz we not use generics
		}
		System.out.println("Sum of Vector eles: "+sum);
	}
}