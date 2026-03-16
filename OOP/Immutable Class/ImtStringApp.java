public class ImtStringApp
{
	public static void main(String c[])
	{
		String s1 = "Good";
		String s2 = "Good";
		String s3 = new String("Good");
		String str = "Bad";
		
		System.out.println("s1: "+s1+" "+System.identityHashCode(s1));	//s1: Good 1890187342
		System.out.println("s2: "+s2+" "+System.identityHashCode(s2));	//s2: Good 1890187342
		System.out.println("s3: "+s3+" "+System.identityHashCode(s3));	//s3: Good 500179317
		
		String newStr = s3.concat(str);
		System.out.println("newStr: "+newStr+" "+System.identityHashCode(newStr));	//newStr: GoodBad 572191680
	}
}