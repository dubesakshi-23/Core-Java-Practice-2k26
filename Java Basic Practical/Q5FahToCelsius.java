/* Q5. Write a java program to enter temperature in Fahrenheit and convert to Celsius.
	Formula :- 
				cel = (fah - 32) * 5 / 9;
*/				

public class Q5FahToCelsius
{
	public static void main(String x[])
	{
		double F,C;
		F = Double.parseDouble(x[0]);
		C = (F - 32) * 5 / 9;
		
		System.out.println("Temp in Celcius = "+C);
	}
}