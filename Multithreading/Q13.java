/*Q13.Problem Statement:
Two threads withdraw money from the same bank account.
Example Input:
 Initial Balance = 1000
 Thread1 withdraws 700
 Thread2 withdraws 500
Example Output:
 Thread1 Withdrawal Successful
 Thread2 Insufficient Balance
Explanation:
 Use synchronized method to protect withdrawal operation.
*/
class Bank{
	private int bal; 
	Bank(){
		bal=1000;
	}
	public synchronized void withdraw(int amount){
		try{
			if(amount<=bal)
			{	bal -= amount;//300
				System.out.println(Thread.currentThread().getName()+" Amount withdrawal successfully!");//700
			}
			else{
				System.out.println(Thread.currentThread().getName()+" have no sufficient balance.");
			}
		}
		catch(Exception e){}
	}
	int getFinalBalance(){
		return bal;
	}
}
class Thread1 extends Thread
{
	private Bank b;
	Thread1(Bank b){
		this.b=b;
	}
	public void run(){
		b.withdraw(700);
	}
}
class Thread2 extends Thread
{
	private Bank b;
	Thread2(Bank b){
		this.b=b;
	}
	public void run(){
		b.withdraw(500);
	}
}
public class Q13{
	public static void main(String x[])throws InterruptedException{
		Bank b = new Bank();
		Thread1 t1 = new Thread1(b);
		Thread2 t2 = new Thread2(b);
		
		t1.setName("Thread1");
		t2.setName("Thread2");
		
		t1.start();
		t2.start();
		
		Thread.sleep(1000);
		System.out.println("Final Account Balance: "+b.getFinalBalance());
	}
}