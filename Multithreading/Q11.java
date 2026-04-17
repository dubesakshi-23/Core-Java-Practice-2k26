/*Q11.Problem Statement:
Create two threads. One prints even numbers and another prints odd numbers from 1 to N.
Example Input:
 N = 10
Example Output:
 Odd: 1 3 5 7 9
 Even: 2 4 6 8 10
Explanation:
Create two separate Runnable classes and start both threads.
*/
import java.util.*;
class EvenTh implements Runnable
{	int no;
	EvenTh(int n){
		no=n;
	}
	public void run(){
		try{
			for(int i=1; i<=no; i++)
			{
				if(i%2 == 0){
					System.out.println("EvenTh: "+i);
					Thread.sleep(500);
				}
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
class OddTh implements Runnable
{	int no;
	OddTh(int n){
		no=n;
	}
	public void run(){
		try{
			for(int i=1; i<=no; i++)
			{
				if(i%2 != 0){
					System.out.println("OddTh: "+i);
					Thread.sleep(500);
				}
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
public class Q11{
	public static void main(String x[]){
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number:");
		int n = sc.nextInt();
		
		Runnable r1 = new EvenTh(n);
		Thread t1 = new Thread(r1);
		t1.start();
		
		Runnable r2 = new OddTh(n);
		Thread t2 = new Thread(r2);
		t2.start();
	}
}
