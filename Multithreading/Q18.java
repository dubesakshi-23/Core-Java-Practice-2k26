/*Q18.Problem Statement:
Create a daemon thread and a user thread.

Example Output:
 User Thread Running
 Daemon Thread Running
Explanation:
Use setDaemon(true) before start().
*/
class MyDaemon extends Thread {
    public void run() {
        while (true) {
            System.out.println("Daemon Thread Running");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

class MyUser extends Thread {
    public void run() {
        System.out.println("User Thread Running");
    }
}

public class Q18 {
    public static void main(String[] args) {

        MyDaemon d = new MyDaemon();
        MyUser u = new MyUser();

        d.setDaemon(true);

        d.start();
        u.start();
    }
}