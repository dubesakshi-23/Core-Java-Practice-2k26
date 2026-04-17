/*Q15.Problem Statement:
Implement simple producer-consumer using wait() and notify().
Example Input:
 Producer produces 1 item
 Consumer consumes 1 item
Example Output:
 Produced: 1
 Consumed: 1
Explanation:
Use synchronized block and wait()/notify() methods.
*/
class Shared {
    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value) {
        try {
            // wait if data is already produced
            while (hasData) {
                wait();
            }

            data = value;
            System.out.println("Produced: " + data);

            hasData = true;
            notify(); // notify consumer
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public synchronized void consume() {
        try {
            // wait if no data available
            while (!hasData) {
                wait();
            }

            System.out.println("Consumed: " + data);

            hasData = false;
            notify(); // notify producer
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

class Producer extends Thread {
    Shared s;

    Producer(Shared s) {
        this.s = s;
    }

    public void run() {
        s.produce(1);
    }
}

class Consumer extends Thread {
    Shared s;

    Consumer(Shared s) {
        this.s = s;
    }

    public void run() {
        s.consume();
    }
}

public class Q15 {
    public static void main(String[] args) {

        Shared s = new Shared();

        Producer p = new Producer(s);
        Consumer c = new Consumer(s);

        p.start();
        c.start();
    }
}