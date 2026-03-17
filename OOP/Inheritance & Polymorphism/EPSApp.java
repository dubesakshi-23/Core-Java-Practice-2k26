//Employee Payroll System

class Employee
{
	int id;
	String name;
	double baseSalary;
	
	Employee(int id,String name,double baseSalary)
	{
		this.id = id;
		this.name = name;
		this.baseSalary = baseSalary;
	}
	
	double calculateSalary()
	{
		return baseSalary;
	}

	void display() 
	{
        System.out.println("ID: " + id + ", Name: " + name);
    }
}
class Manager extends Employee
{
	int teamSize;

    Manager(int id, String name, double baseSalary, int teamSize)
	{
        super(id, name, baseSalary);
        this.teamSize = teamSize;
    }
	
	double calculateSalary()
	{
		double allowance = baseSalary * 0.4;
		double bonus = (teamSize > 10) ? 10000 : 0;
		return baseSalary + allowance + bonus;
	}
}
class Developer extends Employee
{
	int numberOfProjects;
	
	Developer(int id, String name, double baseSalary, int numberOfProjects)
	{
        super(id, name, baseSalary);
        this.numberOfProjects = numberOfProjects;
    }
	
	double calculateSalary()
	{
		double allowance = baseSalary *0.3;
		double extraPay = 2000 * numberOfProjects;
		return baseSalary + allowance + extraPay;
	}
}
class Intern extends Employee
{
	Intern(int id, String name, double baseSalary)
	{
        super(id, name, baseSalary);
    }
	
	double calculateSalary()
	{
		return baseSalary * 0.5;
	}
}
public class EPSApp
{
	public static void main(String x[])
	{
		// Array of Employees (Polymorphism)
		
		Employee emp[] = new Employee[3];
		emp[0] = new Manager(1, "Amit", 50000, 12);
        emp[1] = new Developer(2, "Neha", 40000, 5);
        emp[2] = new Intern(3, "Ravi", 20000);
		
		double maxSalary = 0;
        int maxIndex = 0;
		int cnt = 0;
		
		for(int i=0;i<3;i++)
		{
			double salary = emp[i].calculateSalary();
			if(salary > maxSalary)	// Find max salary
			{
				maxSalary = salary;
				maxIndex = i;
			}
			if (salary > 60000)	// // Count emps having salary > 60000
			{
                cnt++;
            }
		}
		
		//Display result
		System.out.println("Employee with max salary:");
		emp[maxIndex].display();
		
		System.out.println("Salary: " + maxSalary);
        System.out.println("\nEmployees earning above 60000: " + cnt);
	}
}
