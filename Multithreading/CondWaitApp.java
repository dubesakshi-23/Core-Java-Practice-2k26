//Conditional wait() in Thread intercommunication

class Table
{
	public synchronized void showTable(int x)
	{
		try{
			for(int i=1; i<=10; i++)
			{
				System.out.printf("%d X %d = %d\n",x,i,x*i);
				if(i == 5){
					wait(30000); //30sec
				}
				Thread.sleep(1000);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
class Two extends Thread
{
	Table table; //reference variable
	void setTable(Table table){
		this.table = table;
	}
	public void run(){
		table.showTable(2);
	}
}
class Three extends Thread
{
	Table table;
	void setTable(Table table){
		this.table = table;
	}
	public void run(){
		table.showTable(3);
	}
}
public class CondWaitApp
{
	public static void main(String x[])
	{
		Table t = new Table();
		Two two = new Two();
		two.setTable(t);
		two.start();
		
		Three three = new Three();
		three.setTable(t);
		three.start();
	}
}