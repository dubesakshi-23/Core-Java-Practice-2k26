/*
1. Question:
 Create a base class Employee with fields name and salary. Create subclasses Manager and Developer.
The manager gets a 20% bonus on salary.


The developer gets a 10% bonus.
 Write a program to calculate and display the total salary (base + bonus) for each employee.
Explanation:
 This tests how to use inheritance to share fields/methods and override logic for bonus calculations.
*/

class Employee
{
	String name;
	Float salary;
	
	Employee(String n,float s)
	{
		name = n;
		salary = s;
	}
	float calcTotalSalary() //Base Salary
	{
		return salary;
	}
	
	void display()
	{
		System.out.println("Name : "+name);
		System.out.println("Total Salary : "+calcTotalSalary());
	}
}
class Manager extends Employee
{
	Manager(String n,float s)
	{
		super(n,s);
	}
	float calcTotalSalary()
	{
		float bonus = salary * 0.20f;
		return salary + bonus;
	}
}
class Developer extends Employee
{
    Developer(String n, float s)
    {
        super(n, s);
    }

    float calcTotalSalary()
    {
        float bonus = salary * 0.10f;
        return salary + bonus;
    }
}
public class Q1
{
	public static void main(String x[])
	{
		Manager m = new Manager("Sakshi",55000);
		m.display();
		
		Developer d = new Developer("Dipti",45000);
		d.display();
	}
}
