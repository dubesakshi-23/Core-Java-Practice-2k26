import java.lang.*; //not mandatory
class J extends Thread 
{
    boolean running = true;

    public void run() 
	{
        try {
            for(int i=1; i<=5 && running; i++) 
			{
                if(i == 3){
                    running = false; // stop safely
                }
                System.out.println("J = " + i + "\tisAlive: " + isAlive());
                Thread.sleep(100);
            }
        } catch(Exception e) {
            System.out.println("Error is: " + e);
        }
    }
}
class K extends Thread
{
	public void run()
	{
		try{
			for(int i=1; i<=5; i++)
			{	System.out.println("K = "+i);
				Thread.sleep(100);
			}
		}
		catch(InterruptedException e)
		{	System.out.println("Error is: "+e);
		}
	}
}
public class TApp{
	public static void main(String x[])throws InterruptedException
	{
		J j1 = new J();
		j1.start();
		j1.join();
		
		K k1 = new K();
		k1.start();
	}
}