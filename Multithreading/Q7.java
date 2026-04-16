/*Q7.Problem Statement:
Create a thread that prints numbers 1 to 5 with a delay of 1 second between each number.
*/
class Demo extends Thread
{
	public void run(){
		try{
			for(int i=1; i<=5; i++)
			{	System.out.println("i : "+i);
				Thread.sleep(1000);
			}
		}
		catch(InterruptedException e){
			System.out.println(e);
		}
	}
}
public class Q7{
	public static void main(String x[]){
		Demo d = new Demo();
		d.start();
	}
}