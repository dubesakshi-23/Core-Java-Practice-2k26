/*Imagine a theater ticket system where every customer gets a unique ticket number and theater has multiple counter
 for ticket generation purpose
Ticket number must be unique across all counters (instance)
Multiple counters may be running (threads) so the method generating ticket numbers must be synchronized.

Here static synchronization must be ensure no duplicate ticket number across all counter
*/

class TicketGenerator
{
	private static int ticketNo=0;

	public static synchronized int getNextTicket()
	{	++ticketNo;
		try{
			Thread.sleep(500);
		}
		catch(Exception e){
			System.out.println(e);
		}
		return ticketNo;
	}
}
class CounterThread extends Thread
{
	private String customerName;
	CounterThread(String customerName)
	{	this.customerName = customerName;
	}
	public void run()
	{
		int ticket=TicketGenerator.getNextTicket();
		System.out.println(customerName+" got ticket number "+ticket);
	}
}	
public class StaticSyncApp{
	public static void main(String x[]){
		CounterThread t1 = new CounterThread("Ram");
		CounterThread t2 = new CounterThread("Shyam");
		CounterThread t3 = new CounterThread("Ghanshyam");
		t1.start();
		t2.start();
		t3.start();
	}
}