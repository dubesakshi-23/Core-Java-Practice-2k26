public class StringDemo{
	public static void main(String x[]){
		
		//String store in String constant pool
		String s1 = "abc";
		String s2 = "abc";
		System.out.println("HashCode of s1 : "+System.identityHashCode(s1)); // 622488023
		System.out.println("HashCode of s2 : "+System.identityHashCode(s2)); // 622488023
		
		
		//store in Heap
		String s3 = new String("abc");
		String s4 = new String("abc");
		System.out.println("HashCode of s1 : "+System.identityHashCode(s3)); // 112810359
		System.out.println("HashCode of s2 : "+System.identityHashCode(s4)); // 2124308362
	}
}