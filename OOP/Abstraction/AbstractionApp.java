//modify method logic in every child class using overriding

abstract class Employee
{
	abstract void skill();	//will give error if we not override in anyone child class
}
class Developer extends Employee
{
	void skill()
	{
		System.out.println("Good in JAVA syntax & logics.");
	}
}
class Cook extends Employee
{
	void skill() 
	{
		System.out.println("Good in cooking.");
	}
}
public class AbstractionApp
{
	public static void main(String x[])
	{
		Cook c = new Cook();
		c.skill();
		Developer d = new Developer();
		d.skill();
	}
}