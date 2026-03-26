//2. WAP to create vector and store 5 values in it and find the max value from Vector 
import java.util.*;
public class FindMaxOfVector{
	public static void main(String x[]){
		Vector v = new Vector();
		v.add(10);
		v.add(3);
		v.add(67);
		v.add(45);
		v.add(34);
		
		int max = (int)v.get(0);
		Iterator i = v.iterator(); //traverse vector eles one by one
		while(i.hasNext())
		{
			Object obj = i.next();
			if((int)obj > max){
				max = (int)obj;
			}
		}
		System.out.println("MAx val is : "+max);
	}
}