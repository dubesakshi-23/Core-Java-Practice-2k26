/*
4. Question:
 Create a class Student with fields name and marks. Create subclass EngineeringStudent and MedicalStudent.
If marks >= 50, student passes. Otherwise fails.
 Display results for both types of students using an overridden method.


Explanation:
 This tests inheritance for common fields and customized result display logic.
*/
class Student
{
	String name;
	int marks;
	
	Student(String name,int marks)
	{
		this.name = name;
		this.marks = marks;
	}
	void displayResult()
	{
		System.out.println("name : "+name);
		if(marks >= 50)
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
}
class EngineeringStudent extends Student
{
	EngineeringStudent(String name,int marks)
	{
		super(name,marks);
	}
	void displayResult()
	{
		System.out.println("Engineering Student");
		super.displayResult();
		System.out.println();
	}
}
class MedicalStudent extends Student
{
	MedicalStudent(String name,int marks)
	{
		super(name,marks);
	}
	void displayResult()
	{
		System.out.println("Medical Student");
		super.displayResult();
		System.out.println();
	}
}
public class Q4
{
	public static void main(String x[])
	{
		EngineeringStudent es = new EngineeringStudent("Sakshi",100);
		es.displayResult();
		
		MedicalStudent ms = new MedicalStudent("Dips",49);
		ms.displayResult();
	}
}