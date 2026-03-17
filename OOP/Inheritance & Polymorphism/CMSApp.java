////College Management System

import java.util.*;
class Person
{
	int id;
	String name,address,contactNo;

	Person()
	{
		id=0;
		name="";
		address="";
		contactNo="";
	}
	//Accept and store basic person details.
	void addDetails()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter ID:");
		id = sc.nextInt();
		sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Address: ");
        address = sc.nextLine();
        System.out.print("Enter Contact No: ");
        contactNo = sc.nextLine();	
	}
	
	//Display details of a person.
	void displayDetails()
	{
		System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Contact No: " + contactNo);
	}
	
	//Update the address of a person.
	void updateAddress()
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter new Address: ");
        address = sc.nextLine();
	}
	
	//Update contact number.
	void updateContact()
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter new Contact No: ");
        contactNo = sc.nextLine();	
	}
	
	//Display ID, name, and contact number.
	void showBasicInfo() 
	{
		System.out.println("ID: " + id + ", Name: " + name + ", Contact: " + contactNo);
	}
}
class Student extends Person
{
	String courseName;
	int marks[] = new int[3];
	double percentage;
	
	Student()
	{
		super();
		courseName="";
		percentage=0.0;
	}
	
	//Accept marks of three subjects.
	void enterMarks()
	{
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks for 3 subjects:");
        for (int i = 0; i < 3; i++) {
            marks[i] = sc.nextInt();
        }
	}

	//Calculate and store percentage based on marks.
	void calculatePercentage()
	{
		int total=0;
		for(int i=0;i<3;i++)
		{
			total += marks[i];
		}
		percentage = total/3;
	}
	
	// Override displayDetails
    void displayDetails() {
        super.displayDetails();
        System.out.println("Course Name: " + courseName);
        System.out.println("Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.println("Percentage: " + percentage);
    }
}//Student
class Faculty extends Person
{
	String subject;
	double salary;
	int experience;
	
	Faculty()
	{
		super();
		subject="";
		salary=0.0;
		experience=0;
	}
	
	//Assign subject to faculty.
	void assignSubject()
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter Subject: ");
        subject = sc.nextLine();
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
        System.out.print("Enter Experience (years): ");
        experience = sc.nextInt();
	}
	
	//Increase salary by 10% if experience is greater than 5 years.
	void calculateIncrement()
	{
		if (experience > 5) {
            salary += salary * 0.10;
            System.out.println("Salary increment applied!");
        } else {
            System.out.println("No increment (Experience <= 5 years)");
        }
	}
	
	//Display faculty’s subject, salary, and experience.
	void displayFacultyInfo()
	{
		super.displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Salary: " + salary);
        System.out.println("Experience: " + experience + " years");																																																
	}

	// // Override displayDetails
	void displayDetails()
	{
		displayDetails();
	}
}//Faculty
public class CMSApp
{
	public static void main(String x[])
	{
		Student s = new Student();
		Faculty f = new Faculty();
		
		System.out.println("\n***Student Operations***\n");
		//add student details
		s.addDetails();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Course Name: ");
		s.courseName = sc.nextLine();
		
		s.enterMarks();
		s.calculatePercentage();
		s.updateContact();
		
		//display all student details
		System.out.println("\n***All Student Details***\n");
		s.displayDetails();
		
		System.out.println("\n***Faculty Operations***\n");
		//add faculty details
		f.addDetails();
		
		f.assignSubject();
		f.calculateIncrement();
		f.updateAddress();
		
		System.out.println("\n***All Faculty Details***\n");
		f.displayFacultyInfo();
	}
}