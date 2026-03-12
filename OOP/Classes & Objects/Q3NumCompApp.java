/*3. Compare Two Numbers
Create a class NumberComparison with a method compare that checks if two numbers are equal, greater, or less.
Explanation: Introduces conditional statements in a method.
*/

class NumberComparison{
	String compare(int a,int b)
	{
		if(a == b)
            return "Numbers are equal.";
        else if(a > b)
            return a + " is greater.";
        else
            return a + " is less.";
	}
}
public class Q3NumCompApp{
	public static void main(String x[]){
		NumberComparison n = new NumberComparison();
		NumberComparison n1 = new NumberComparison();
		System.out.println(n1.compare(5,5));
		System.out.println(n.compare(2,2));
		System.out.println(n.compare(2,8));
		System.out.println(n.compare(8,2));
	}
}
