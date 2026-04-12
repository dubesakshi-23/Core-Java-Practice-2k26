//WAP to find duplicated charachter from String
/*	1.Input a string
	2.Count frequency of each character
	3.Print only duplicate characters (count > 1)
*/
import java.util.*;
public class FindDuplicates{
	public static void main(String x[]){
		
		LinkedHashMap<Character,Integer> map = new LinkedHashMap<Character,Integer>();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter string:");
		String str = sc.nextLine();
		for(int i=0; i<str.length(); i++)
		{
			Integer count = map.get(str.charAt(i));
			if(count==null)
			{	map.put(str.charAt(i),1);
			}
			else{
				++count;
				map.put(str.charAt(i),count);
			}
		}
		boolean found = false;
		Set<Map.Entry<Character,Integer>> mapSet = map.entrySet();
		for(Map.Entry<Character,Integer> m:mapSet)
		{
			if(m.getValue()>1)
			{	
				if(!found) {
					System.out.println("duplicated characters found:");
					found = true;
				}
				System.out.println(m.getKey()+"------->"+m.getValue());
			}
		}
		if(!found){	
			System.out.println("no duplicates found");
		}
	}
}