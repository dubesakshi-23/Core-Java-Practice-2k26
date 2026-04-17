/*Q12.Problem Statement:
Create a shared counter variable. Two threads increment the counter 5 times each.

Example Output:
 Final Counter Value: 10
Explanation:
Use synchronized keyword to avoid race condition.
*/
class Counter {
    private int count = 0;

    // synchronized method to avoid race condition
    public synchronized void increment() {
        count++;
		System.out.println(count);
    }

    public int getCount() {
        return count;
    }
}

class MyThread extends Thread {
    Counter c;

    MyThread(Counter c) {
        this.c = c;
    }

    public void run() {
		try{
        for (int i = 1; i <= 5; i++) {
			Thread.sleep(500);
            c.increment();
        }
		}
		catch(Exception e){}
    }
}

public class Q12 {
    public static void main(String[] args) throws Exception {

        Counter c = new Counter();

        MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);

        t1.start();
        t2.start();

        // wait for both threads to finish
        t1.join();
        t2.join();

        System.out.println("Final Counter Value: " + c.getCount());
    }
}