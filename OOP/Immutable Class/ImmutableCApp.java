final class Student
{
	private final int rno;
	private final String name;
	private final String aadhar;
	
	public Student(int rno,String name,String aadhar)
	{
		this.rno = rno;
		this.name = name;
		this.aadhar = aadhar;
	}
	
	public int getRno()
	{
		return rno;
	}
	public String getName()
	{
		return name;
	}
	public String getAadhar()
	{
		return aadhar;
	}
	/*public String setName(String name)
	{
		this.name = name;
	}*/ // error: cannot assign a value to final variable name
}
public class ImmutableCApp 
{
	public static void main(String x[])
	{
		Student s1 = new Student(1,"Sakshi","123443216745");
		int rno = s1.getRno();
		String name = s1.getName();
		String aadhar = s1.getAadhar();
		
		//s1.rno = 4; // error: rno has private access in Student
		//s1.setName("Dipti"); //error
		
		System.out.println("Roll No. : "+rno);
		System.out.println("Name: "+name);
		System.out.println("Aadhar: "+aadhar);
	}
}