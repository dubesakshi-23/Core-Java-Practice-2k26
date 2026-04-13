/* WAP to input string from keyboard and convert its first letter to capital
input: good morning india
putput: Good Morning India
*/
import java.util.*;
public class SBApp
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter string:");
		String s = sc.nextLine();
		System.out.println("original string: "+s);
		String words[] = s.split(" ");

		StringBuffer sb = new StringBuffer();

		for(String word:words)
		{
			System.out.println(word);
			char ch = word.charAt(0);

			if(ch>='a' && ch<='z')
			{
				ch = (char)((int)ch-32);
			}
			sb.append(ch+""+word.substring(1)+" ");
		}
		System.out.println("after modifying string: "+sb);
	}
}