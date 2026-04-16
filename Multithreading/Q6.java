/*Q6.Problem Statement:
Write a program to display the name of the currently executing thread.

Example Output:
 Current Thread: Thread-0
Explanation:
Use Thread.currentThread().getName() inside run() method.
*/
class MyThread extends Thread {
    public void run() {
        System.out.println("Current Thread: " + Thread.currentThread().getName());
    }
}

public class Q6 {
    public static void main(String x[]) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();
    }
}