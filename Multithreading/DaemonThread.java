class MyThread extends Thread {
    public void run() {
        while(true) {
            System.out.println("Daemon thread running...");
            try {
                Thread.sleep(1000);
            } catch(Exception e) {}
        }
    }
}

public class DaemonThread {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.setDaemon(false);  //Your thread is now a user thread (not daemon) if we make it true then it will become daemon thread
        //t.setDaemon(true);
		t.start();

        System.out.println("Main thread finished"+t.isDaemon());
    }
}