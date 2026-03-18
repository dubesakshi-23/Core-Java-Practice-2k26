//Q1. Bank Interest Calculation – Abstract Class

abstract class BankAccount{
	int accountNumber;
	double balance;
	
	BankAccount(int accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
	
	abstract double calculateInterest();
	
	void deposit(double amt){
		balance += amt;
	}
	
	void withdraw(double amt){
		if(balance > 0 && amt <= balance){
			balance -= amt;
			System.out.println(amt+" withdraw successfully!");
			System.out.println("Account Balance: "+balance);
		}
		else{
			System.out.println("Insufficient balance for account: " + accountNumber);
		}
	}
}
class SavingAccount extends BankAccount{
	
	SavingAccount(int accNo, double bal){
        super(accNo, bal);
    }
	double calculateInterest(){
		return balance * 0.06;
	}
}
class CurrentAccount extends BankAccount{
	
	CurrentAccount(int accNo, double bal){
        super(accNo, bal);
    }
	double calculateInterest(){
		return balance * 0.04;
	}
}
class FixedDepositAccount extends BankAccount{
	
	FixedDepositAccount(int accNo, double bal){
        super(accNo, bal);
    }
	double calculateInterest(){
		return balance * 0.075;
	}
}
public class Q1BankApp{
	public static void main(String x[]){
	
		//array of 6 accounts (mix of all three types).
		BankAccount ba[] = new BankAccount[6];
		
		ba[0] = new SavingAccount(101, 10000);
        ba[1] = new CurrentAccount(102, 15000);
        ba[2] = new FixedDepositAccount(103, 20000);
        ba[3] = new SavingAccount(104, 12000);
        ba[4] = new CurrentAccount(105, 18000);
        ba[5] = new FixedDepositAccount(106, 25000);
		
		double maxInterest = 0;
		BankAccount maxAccount = null;
		
		for(BankAccount acc : ba)
		{
			double interest = acc.calculateInterest();
			
			//update balance
			acc.deposit(interest);

            System.out.println("Account: " + acc.accountNumber +
                    " | Interest: " + interest + " | New Balance: " + acc.balance);
					
			if(interest > maxInterest){
				maxInterest = interest;
				maxAccount = acc;
			}
		}
		System.out.println("\nHighest Interest Earned:");
        System.out.println("Account Number: " + maxAccount.accountNumber + " | Interest: " + maxInterest);
	}	
}