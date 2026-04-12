public class NumberClassMethods{
	public static void main(String arg[]){
		//converting reference to primitive
		Byte b = -124;
		int i = b.intValue();
		byte x = b.byteValue();
		//char c = b.charValue(); //CT error char is unsigned
		double d = b.doubleValue();
		float f = b.floatValue();
		String s = String.valueOf(b);
		
		String str = "1234";
		int no = Integer.parseInt(str);
		
		System.out.println("int i : "+i);
		System.out.println("byte x : "+x);
		System.out.println("double d : "+d);
		System.out.println("float f : "+f);
		System.out.println("String s : "+s);
		System.out.println("int str : "+no);
		
	}
}