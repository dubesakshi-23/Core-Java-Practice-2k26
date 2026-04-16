/*Q1.Problem Statement:
Write a Java program to create a thread by extending the Thread class that prints numbers from 1 to N.
*/
class Num extends Thread
{	int n=5;
	public void run(){
		try{
			for(int i=1; i<=n; i++)
			{
				System.out.println("i = "+i);
				Thread.sleep(500);
			}
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
public class Q1
{
	public static void main(String x[])
	{
		Num n = new Num(); //new thread
		n.start(); //runnable/running
	}
}