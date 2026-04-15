class T implements Runnable
{
	public void run(){
		try{
			for(int i=1; i<=5; i++)
			{
				Thread t = Thread.currentThread();
				System.out.println(t.getName()+"\t"+i);
				Thread.sleep(1000);
			}
		}
		catch(Exception e)
		{
			System.out.println("Error is: "+e);
		}
	}
}
public class RunnableAPP
{
	public static void main(String x[])
	{
		Runnable r = new T();//upcasting
		Thread t1 = new Thread(r,"First");
		t1.setName("Fiiirst");
		t1.start();
		Thread t2 = new Thread(r,"Second");
		t2.start();
	}
}