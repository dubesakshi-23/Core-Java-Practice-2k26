/*Q14.Problem Statement:
 Create two threads. Ensure second thread starts only after first thread finishes.

Example Output:
 Thread 1 Completed
 Thread 2 Started
Explanation:
 Use join() method to make main thread wait.
 */
class T1 extends Thread
{
	public void run(){
		System.out.println("Thread 1 Completed");
	}
}
class T2 extends Thread
{
	public void run(){
		System.out.println("Thread 2 Started");
	}
}
public class Q14{
	public static void main(String x[])throws InterruptedException{
		T1 t1 = new T1();
		T2 t2 = new T2();
		t1.start();
		t1.join();
		t2.start();
	}
} 