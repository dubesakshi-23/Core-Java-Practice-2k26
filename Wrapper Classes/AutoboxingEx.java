public class AutoboxingEx{
	public static void main(String x[]){
		
		//Autoboxing (primitive to reference)
		int a=100;
		Integer b=a; 
		System.out.println("A is "+a);
		System.out.println("B is "+b);
		
		//Auto unboxing (reference to primitive)
		Float c=10.5f;
		float d=c;
		System.out.println("C is "+c);
		System.out.println("D is "+d);
		
		int e=12345;
		Float s=(float)e;
		System.out.println(s); //primitive to reference allowed but sometimes reference to primitive fails
		
		Integer n1=12;
		long n2 = n1.longValue(); //so this is the solution
		System.out.println("n1 is "+n1);
		System.out.println("n2 is "+n2);
	}
}