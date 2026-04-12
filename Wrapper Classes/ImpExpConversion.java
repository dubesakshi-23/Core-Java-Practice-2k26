public class ImpExpConversion{
	public static void main(String x[]){
		int a=10;
		long b=a; //implicit conversion
		System.out.println("B is "+b);
		
		int c;
		long d=100;
		//c=d; //lossy conversion
		
		c = (int)d; //explicit conversion
		System.out.println("C is "+c);
		
	}
}