/*Q10. Problem Statement:
Create two threads and assign different priorities.

Example Output:
 Thread-1 Priority: 8
 Thread-2 Priority: 3
Explanation:
 Use setPriority() method. Priority ranges from 1 to 10.
*/
class Th extends Thread
{
	public void run(){
		System.out.println(Thread.currentThread().getName() +
                " Priority: " + Thread.currentThread().getPriority());
	} 
}
public class Q10{
	public static void main(String x[]){
		Th t1 = new Th();
		t1.setName("Thread-1");
		t1.setPriority(Thread.MAX_PRIORITY);

		Th t2 = new Th();
		t2.setName("Thread-2");
		t2.setPriority(Thread.MIN_PRIORITY);

		t1.start();
		t2.start();
	}
}