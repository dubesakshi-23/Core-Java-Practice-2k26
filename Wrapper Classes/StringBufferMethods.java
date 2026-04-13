public class StringBufferMethods{
	public static void main(String x[]){
		StringBuffer sb = new StringBuffer("good");
		System.out.println("before append : "+sb+"\t"+System.identityHashCode(sb));
		StringBuffer s = sb.append(" morning");
		System.out.println("after append : "+s+"\t"+System.identityHashCode(s));
		
		s.insert(0,"very ");
		System.out.println("after insert : "+s+"\t"+System.identityHashCode(s));
		
		s.delete(0,4);
		System.out.println("after delete : "+s+"\t"+System.identityHashCode(s));
	}
}