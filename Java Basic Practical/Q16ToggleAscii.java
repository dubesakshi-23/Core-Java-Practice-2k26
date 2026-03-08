/*Q16. Write a Java program that takes an alphabet character and toggles its case using ASCII values and operators.
        Example: a → A, Z → z.
*/

import java.util.Scanner;

public class Q16ToggleAscii
{
	public static void main(String x[])
	{
		char ch;
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter an alphabet: ");
		ch = sc.next().charAt(0);
		
		// ch = x[0].charAt(0); //using cmd line arg

		if(ch >= 'A' && ch <= 'Z')
		{
			ch = (char)(ch + 32);   // convert to lowercase
		}
		else if(ch >= 'a' && ch <= 'z')
		{
			ch = (char)(ch - 32);   // convert to uppercase
		}
		else
		{
			System.out.println("Not an alphabet");
			return;
		}

		System.out.println("Toggled case: " + ch);
	}
}
