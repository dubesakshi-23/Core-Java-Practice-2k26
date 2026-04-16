/*Q8.Problem Statement:
Create a thread and check whether it is alive before and after execution.

Example Output:
 Before start: false
 After start: true
Explanation:
 Use isAlive() method before and after calling start().
*/
class Sample extends Thread
{
	public void run(){
		try{
			Thread.sleep(1000);
		}
		catch(InterruptedException e){
			System.out.println(e);
		}
	}
}
public class Q8{
	public static void main(String x[]){
		Sample t = new Sample();
		System.out.println("Before start: " + t.isAlive()); // false
        t.start();
        System.out.println("After start: " + t.isAlive());  // true
	}
}