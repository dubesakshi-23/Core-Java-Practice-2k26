/*Q4.Problem Statement:
Create a thread that prints odd numbers from 1 to 10.
*/
class Odd extends Thread
{
	public void run(){
		try{
			System.out.println("Odd numbers:");
			for(int i=1; i<=10; i++)
			{
				if(i%2 != 0)
					System.out.println("i = "+i);
				Thread.sleep(500);
			}
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
public class Q4{
	public static void main(String x[]){
		Odd o = new Odd();
		o.start();
	}
}