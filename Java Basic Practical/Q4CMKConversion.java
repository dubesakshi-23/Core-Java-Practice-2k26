/* Q4. Write a java program to enter length in centimeter and convert into meter and kilometer.
	1m = 100cm
	1km = 100000cm
*/

public class Q4CMKConversion
{
	public static void main(String x[])
	{
		double cm,m,km;
		cm = Double.parseDouble(x[0]);//enter length in centimeter = 100cm
		m = cm/100;		//m = 100/100=1m
		km = cm/100000;	//km = 100/100000=0.001
		System.out.println(cm+" cm = "+m+" m");
		System.out.println(cm+" cm = "+km+" km");
	}
}