/*
9. Question:
 Create base class Employee with method calculateBonus().
PermanentEmployee bonus = 25% of salary.

ContractEmployee bonus = 10% of salary.
 Print bonus using a common reference to demonstrate runtime polymorphism.

Explanation:
 Tests dynamic method dispatch where base-class reference holds subclass objects.
*/

class Employee
{
    double salary;

    Employee(double salary)
    {
        this.salary = salary;
    }

    double calculateBonus()
    {
        return 0;
    }
}

class PermanentEmployee extends Employee
{
    PermanentEmployee(double salary)
    {
        super(salary);
    }

    double calculateBonus()	//override
    {
        return salary * 0.25;   // 25% bonus
    }
}

class ContractEmployee extends Employee
{
    ContractEmployee(double salary)
    {
        super(salary);
    }

    double calculateBonus() //override
    {
        return salary * 0.10;   // 10% bonus
    }
}

public class Q9
{
    public static void main(String[] args)
    {
        Employee e1 = new PermanentEmployee(40000);
        Employee e2 = new ContractEmployee(40000);

        System.out.println("Permanent Employee Bonus: " + e1.calculateBonus()); //PermanentEmployee.calculateBonus()
        System.out.println("Contract Employee Bonus: " + e2.calculateBonus());  //ContractEmployee.calculateBonus()
    }
}