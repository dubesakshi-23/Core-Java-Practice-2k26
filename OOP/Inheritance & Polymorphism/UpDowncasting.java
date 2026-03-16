class Course
{
	void enroll()
	{
		System.out.println("Enroll On-off cources..");
	}
	void courseFees()
	{
		System.out.println("Based on online/offline.");
	}
}
class OnlineCourse extends Course
{
	void attendOnline()
	{
		System.out.println("You can attend online.");
	}
	
	void courseFees() //overriding
	{
		System.out.println("Fees of online course.");
	}
}
class OfflineCourse extends Course
{
	void attendOffline()
	{
		System.out.println("You can attend offline.");
	}
	void courseFees() //overriding
	{
		System.out.println("Fees of offline course.");
	}
}
public class UpDowncasting
{
	public static void main(String x[])
	{
		/* Upcasting */
		System.out.println("\n----Upcasting1----\n");
		Course c = new OnlineCourse(); //aacess only parent methods
		c.enroll();	//compile time la only enroll method miltey, object tr runtime la bntoy
		//c.attendOnline(); //that's why not able to call childs method
		
		c.courseFees();	//overrided method call hoil. /*  This is Dynamic method dispatch => parent cha ref. runtime la overrided method la call krtoy.*/
		
		/* Downcasting */
		System.out.println("\n----Downcasting1----\n");
		
		if(c instanceof OnlineCourse)
		{
			OnlineCourse on = (OnlineCourse)c;
			on.enroll();
			on.attendOnline();
			on.courseFees();
		}
		
		/* Upcasting */
		System.out.println("\n----Upcasting2----\n");
		c = new OfflineCourse();
		c.enroll();
		c.courseFees();
		
		/* Downcasting */
		System.out.println("\n----Downcasting2----\n");
		
		if(c instanceof OfflineCourse)
		{
			OfflineCourse oc = (OfflineCourse)c;
			oc.enroll();
			oc.courseFees();
			oc.attendOffline();
		}
	}
}