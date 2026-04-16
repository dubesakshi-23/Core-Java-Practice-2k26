/*Q3.Problem Statement:
Create a thread that prints even numbers from 1 to 10.
*/
class Even extends Thread
{
	public void run(){
		try{
			System.out.println("Even numbers:");
			for(int i=1; i<=10; i++)
			{
				if(i%2 == 0)
					System.out.println("i = "+i);
				Thread.sleep(500);
			}
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
public class Q3{
	public static void main(String x[]){
		Even e = new Even();
		e.start();
	}
}