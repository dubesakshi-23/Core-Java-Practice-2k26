/*Q9.Problem Statement:
Create a thread and set its name as “MyThread”.
*/
class SetTName extends Thread
{
	public void run(){
		try{
		System.out.println("Thread name : "+Thread.currentThread().getName());
			Thread.sleep(1000);
		}
		catch(InterruptedException e){
			System.out.println(e);
		}
	}
}
public class Q9{
	public static void main(String x[]){
		SetTName t = new SetTName();
		t.setName("MyThread");
        t.start();
	}
}	