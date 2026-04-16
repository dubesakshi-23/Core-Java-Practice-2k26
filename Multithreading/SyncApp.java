class BankAccount{
	private int balance=100;
	
	//Method level synchronization => no race condition occurs
	//synchronized => Lock is applied on object (BankAccount)
	public synchronized void updateBalance(int amount) //50
	{
		int temp=balance; //100
		Thread t = Thread.currentThread();
		System.out.println(t.getName()+" Read Balance "+balance);
		temp += amount; //100+50=150
		try{
			Thread.sleep(100);
		}
		catch(InterruptedException e){
			System.out.println("Error: "+e);
		}
		balance = temp;
		System.out.println(t.getName()+" Write new balance "+balance);
	}
	
	public int getFinalBalance(){
		return balance;
	}
}
class Deposite extends Thread{
	private BankAccount bc; //100
	public void setAccount(BankAccount bc){ //100
		this.bc = bc;
	}
	public void run()
	{
		bc.updateBalance(50);
	}
}
class Withdraw extends Thread{
	private BankAccount bc; //100
	public void setAccount(BankAccount bc){
		this.bc = bc;
	}
	public void run()
	{
		bc.updateBalance(-30);
	}
}
public class SyncApp{
	public static void main(String x[]) throws InterruptedException{
		BankAccount ba = new BankAccount();
		
		Deposite d = new Deposite();
		d.setName("Deposite Thread");
		d.setAccount(ba);
		d.start();
		
		Withdraw w = new Withdraw();
		w.setName("Withdraw Thread");
		w.setAccount(ba);
		w.start();
		
		Thread.sleep(1000);
		System.out.println("Final Balance is "+ba.getFinalBalance());
	}
}