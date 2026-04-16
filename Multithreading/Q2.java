/*Q2.Problem Statement:
Write a program to create a thread using the Runnable interface that prints “Hello Multithreading” 3 times.
*/
class Hello implements Runnable
{
	public void run(){
		try{
			int i=1;
			while(i<=3){
				System.out.println("Hello Multithreading");
				Thread.sleep(200);
				i++;
			}
		}
		catch(Exception e){
			System.out.println("Error is: "+e);
		}
	}
}
public class Q2{
	public static void main(String x[]){
		Runnable r = new Hello();
		Thread t = new Thread(r);
	
		t.start();
	}
}