/*
5. Question:
 Create a base class Staff with a method incrementSalary().
For TeachingStaff, salary increases by 15%.


For NonTeachingStaff, salary increases by 10%.
 Print new salaries using method overriding.


Explanation:
 This tests inheritance with percentage-based calculations in subclasses.
*/

class Staff
{
	float salary;
	
	Staff(float s)
	{
		salary = s;
	}
	float incrementSalary()
	{
		return salary;
	}
	void display()
	{
		System.out.println("New Salary : "+incrementSalary());
	}
}
class TeachingStaff extends Staff
{
	TeachingStaff(float s)
	{
		super(s);
	}
	
	float incrementSalary()
	{
		System.out.println("TeachingStaff Salary...");
		float inc = salary * 0.15f;
		return salary + inc;
	}
}
class NonTeachingStaff extends Staff
{
	NonTeachingStaff(float s)
	{
		super(s);
	}
	
	float incrementSalary()
	{
		System.out.println("NonTeachingStaff Salary...");
		float inc = salary * 0.1f;
		return salary + inc;
	}
}
public class Q5
{
	public static void main(String x[])
	{
		TeachingStaff t = new TeachingStaff(45000);
		t.display();
		
		NonTeachingStaff n = new NonTeachingStaff(25000);
		n.display();
	}
}