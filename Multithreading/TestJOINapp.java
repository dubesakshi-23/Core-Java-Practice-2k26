class AROBO extends Thread
{
	public void run()
	{
		try{
			System.out.println("I am feeting 4 door");
			Thread.sleep(10000);
			System.out.println("I am feeting bumper & dickky");
			Thread.sleep(10000);
			System.out.println("I am feeting 4 wheels & lights");
			Thread.sleep(10000);
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
class BROBO extends Thread
{
	public void run()
	{
		try{
			System.out.println("I am painting 4 door");
			Thread.sleep(100);
			System.out.println("I am painting bumper & dickky");
			Thread.sleep(100);
			System.out.println("I am painting 4 wheels & lights");
			Thread.sleep(100);
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
public class TestJOINapp
{
	public static void main(String x[])throws Exception
	{
		AROBO a = new AROBO();
		a.start(); 
		a.join();
		
		BROBO b = new BROBO();
		b.start();
	}
}
