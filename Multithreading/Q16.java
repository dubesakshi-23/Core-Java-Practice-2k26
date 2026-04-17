/*Q16.Problem Statement:
Create a thread that runs for 5 seconds. Interrupt it after 2 seconds.

Example Output:
 Thread Interrupted
Explanation:
 Use interrupt() and handle InterruptedException.
 */
class S extends Thread {
    public void run() {
        try {
            System.out.println("Thread started...");
            Thread.sleep(5000);
            System.out.println("Thread completed");
        } 
        catch (InterruptedException e) {
            System.out.println("Thread Interrupted");
        }
    }
}

public class Q16 {
    public static void main(String[] args) throws Exception {

        S t = new S();
        t.start();
        Thread.sleep(2000);

        t.interrupt();
		System.out.println("Interrupted status: " + t.isInterrupted());
    }
}
 