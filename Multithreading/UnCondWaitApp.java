//UnConditional wait()
//Inter-thread communication using wait(), notify() and notifyAll()

import java.util.*;
class Table
{
	public synchronized void showTable(int x)
	{
		try{
			for(int i=1; i<=10; i++)
			{
				System.out.printf("%d X %d = %d\n",x,i,x*i);
				if(i == 5){
					wait(); //time is not specified here so Thread will restart only when we use notify() or notifyAll()
				}
				Thread.sleep(1000);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
	
	synchronized void recall()
	{
		try{
			//notify();
			notifyAll();
		}
		catch(Exception e){
			System.out.println("Error : "+e);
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
public class UnCondWaitApp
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
		
		do{
			Scanner sc = new Scanner(System.in);
			String msg = sc.nextLine();
			if(msg.equals("restart")){
				t.recall();
			}
			if(msg.equals("stop")){
				System.exit(0);
			}
		}while(true);
	}
}