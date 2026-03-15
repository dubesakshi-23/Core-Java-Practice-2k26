class S
{	
	//1.declare private constructor
	private S()
	{
		System.out.println("I am Singleton constructor. "+System.identityHashCode(this));// 1997287019
	}
	
	//2.declare static reference of same class with null value
	private static S s1 = null;	

	//3.create one static method + logic  & return reference of class
	public static S getInstance()
	{
		System.out.println("initial Hashcode of ref s1 "+s1); //null  //identityHashCode=0
		
		if(s1 == null) //null == null = True
		{
			s1 = new S(); //object created (s1 = 1000)
		}
		return s1;		
	}
}
public class SingletonClass{
	public static void main(String x[])
	{
		S s1 = S.getInstance(); //s1 = 1000
		S s2 = S.getInstance(); //s2 = 1000
		S s3 = S.getInstance(); //s3 = 1000
		
		System.out.println("Hashcode of ref s1 "+System.identityHashCode(s1));//1997287019 // only 1 object created per app.
		System.out.println("Hashcode of ref s2 "+System.identityHashCode(s1));//1997287019 
		System.out.println("Hashcode of ref s3 "+System.identityHashCode(s1));//1997287019 

	}
}