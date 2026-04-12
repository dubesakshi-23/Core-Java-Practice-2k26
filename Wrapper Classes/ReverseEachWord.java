/* WAP to input string and reverse every word of the string
input: abc mno pqr
output: cba onm rqp
*/
import java.util.*;
public class ReverseEachWord{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter string:");
		String str = sc.nextLine();
		
		System.out.println("Before reverse: "+str);
		String newString = revWord(str);
		System.out.println("After revString: "+newString);
	}
	public static String revWord(String s)
	{
		String words[] = s.split(" ");
		String result = " ";
		for(String word:words)
		{
			for(int i=(word.length()-1); i>=0; i--)
			{
				result += word.charAt(i);
			}
			result = result+" ";
		}
		return result;
	}
}