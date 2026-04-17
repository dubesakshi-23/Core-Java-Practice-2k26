/*Q20.Problem Statement:
Create two threads printing messages from a shared method. Use synchronized block.

Example Output:
 Thread-1: Message
 Thread-2: Message
Explanation:
Use synchronized(this) block to prevent simultaneous access.
*/
class SyncBlock{
	public void printMessage(String name)
	{
		synchronized(this){
			System.out.println(name+": Message");
			try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println(e);
            }
		}
	}
}
class A extends Thread
{
	SyncBlock s;
    A(SyncBlock s) {
        this.s = s;
    }

    public void run() {
        String tname = Thread.currentThread().getName();
        s.printMessage(tname);
    }
}
public class Q20{
	public static void main(String x[]){
		SyncBlock s = new SyncBlock();
		A a1 = new A(s);
		A a2 = new A(s);
		a1.setName("Thread-1");
		a2.setName("Thread-2");
		
		a1.start();
		a2.start();
	}
}