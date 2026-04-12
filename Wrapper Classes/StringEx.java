public class StringEx{
	public static void main(String x[]){
		char ch[] = new char[]{'g','o','o','d',' ','m','o','r','n','i','n','g',' ','I','n','d','i','a'};
		String c = new String(ch);
		System.out.println(c.length());	// good morning India //18
		String s = new String(ch,5,7);
		System.out.println(s);	// morning
		
		byte b[] = new byte[]{97,98,99,101};
		String s1 = new String(b);
		System.out.println(s1);	// abce
	}
}