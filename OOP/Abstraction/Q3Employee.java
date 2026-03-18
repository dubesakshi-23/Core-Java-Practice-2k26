//Q3. Employee Performance System

abstract class Employee
{
	int id;
	String name;
	
	 Employee(String name, int id){
        this.name = name;
        this.id = id;
    }
	
	abstract int performanceScore();
}
class Developer extends Employee
{
	int completedTasks;
	
	Developer(String name, int id, int completedTasks){
        super(name, id);
        this.completedTasks = completedTasks;
    }
	int performanceScore()
	{
		return completedTasks * 10;
	}
}
class Tester extends Employee
{
	int bugsFound;
	
	Tester(String name, int id, int bugsFound){
        super(name, id);
        this.bugsFound = bugsFound;
    }
	int performanceScore()
	{
		return bugsFound * 5;
	}
}
class Manager extends Employee
{
	int teamHandled , projectsDelivered ;
	
	Manager(String name, int id, int teamHandled, int projectsDelivered){
		super(name, id);
		this.teamHandled = teamHandled;
		this.projectsDelivered = projectsDelivered;
	}
	int performanceScore()
	{
		return (teamHandled * 20) + (projectsDelivered * 15);
	}
}
public class Q3Employee
{
	public static void main(String x[])
	{
		Employee emp[] = new Employee[4];
		
		emp[0] = new Developer("A", 101, 6);   // 60
        emp[1] = new Tester("B", 102, 20);     // 100
        emp[2] = new Manager("C", 103, 2, 3);  // 85
        emp[3] = new Developer("D", 104, 10);  // 100
		
		for(Employee e : emp)
		{
			int score = e.performanceScore();
			if(score >= 80){
				System.out.println("Name: " + e.name + " | ID: " + e.id + " | Score: " + score);
			}
		}
	}	
}