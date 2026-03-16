/*
2. Question:
 Create a class BankAccount with a method calculateInterest(). Create subclasses SavingsAccount (interest rate 5%) and CurrentAccount (interest rate 3%).
 Calculate interest for different account types and display it.
Explanation:
 This tests inheritance with customized implementations in child classes.
*/

class BankAccount
{
	String name;
	float balance;
	
	BankAccount(String n,float b)
	{
		name = n;
		balance = b;
	}
	
	float calculateInterest()
	{
		return 0;
	}
	
	void display()
	{
		System.out.println("Account Holder : "+name);
		System.out.println("Balance : "+balance);
		System.out.println("Interest : "+calculateInterest());
	}
}
class SavingsAccount extends BankAccount
{
	SavingsAccount(String n, float b)
    {
        super(n, b);
    }
	
	float calculateInterest()
	{
		return balance * 0.05f;
	}
}
class CurrentAccount extends BankAccount
{
	CurrentAccount(String n, float b)
    {
        super(n, b);
    }
	
	float calculateInterest()
	{
		return balance * 0.03f;
	}
}
public class Q2
{
	public static void main(String x[])
	{
		SavingsAccount sa = new SavingsAccount("Sakshi",50000);
		sa.display();
		
		CurrentAccount ca = new CurrentAccount("Dipti",60000);
		ca.display();
	}
}