/* Q6. Write a java program to enter temperature in Celsius and convert it into Fahrenheit.
		Formula :-  
				fah = (cel * 9 / 5) + 32;
*/
public class Q6CelciusToFah
{
	public static void main(String x[])
	{
		double F,C;
		C = Double.parseDouble(x[0]);
		F = (C*9/5)+32;//(32*9/5)+32=(288/5)+32=89.6
		
		System.out.println("Temp in Fahrenheit = "+F);
	}
}