/*Q5. Problem Statement:
Create two threads. First thread prints numbers 1 to 5. Second thread prints numbers 6 to 10.
*/
class First extends Thread
{
	public void run(){
		try{
			for(int i=1; i<=5; i++)
			{
				System.out.println("first = "+i);
			}
		}
		catch(Exception e){}
	}
}
class Second extends Thread
{
	public void run(){
		try{
			for(int i=6; i<=10; i++)
			{
				System.out.println("sec = "+i);
			}
		}
		catch(Exception e){}
	}
}	
public class Q5{
	public static void main(String x[]){
		First f = new First();
		f.start();
		Second s = new Second();
		s.start();
	}
}	