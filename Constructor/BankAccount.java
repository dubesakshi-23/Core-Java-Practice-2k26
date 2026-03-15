/*Problem:
 Create a class BankAccount with fields:
 accNo, accHolder, balance.
 Use:
A default constructor to set balance = 1000
A parameterized constructor to initialize all fields
A method deposit() to add money
A method display() to show details.

Hint: Use constructor overloading for default and parameterized constructors.
Explanation:
 This question tests constructor overloading — how multiple constructors can initialize objects differently.
*/

import java.util.*;

class BankAccount{
	int accNo;
	String accHolder;
	double balance;
	
	//default constructor
	BankAccount()
	{
		balance = 1000f;
	}
	
	//parameterized constructor
	BankAccount(int accNo, String accHolder, double balance)
	{
		this.accNo = accNo;
		this.accHolder = accHolder;
		this.balance = balance;
	}
	
	//method deposit() to add money
	void deposit(double amount)
	{
		balance += amount;		
		System.out.println("Amount Deposited: "+amount);
	}
	
	//method display() to show details
	void display()
	{
		System.out.println("Account Number: "+accNo);
		System.out.println("Account Holder: "+accHolder);
		System.out.println("Total Balance: "+balance);
		System.out.println();
	}
	
	public static void main(String x[])
	{
		BankAccount b1 = new BankAccount();
		b1.deposit(2000);
		b1.display();
		
		BankAccount b2 = new BankAccount(11,"Sakshi Dube",5000);
		b2.deposit(500);
		b2.display();
	}
}