//synchronized block

class Printer
{
	void printDocument(String document)
	{
		Thread t = Thread.currentThread();
		String name = t.getName();
		System.out.println(name+" Thread "+document+" preparing for printing");
		synchronized(this)
		{
			System.out.println(name+" Thread is printing document");
			try{
				Thread.sleep(6000);
			}
			catch(Exception e){
				System.out.println("Error is: "+e);
			}
		}
	}
}
class First extends Thread
{
	private String document;
	private Printer p;
	void setDocument(String document)
	{
		this.document = document;
	}
	void setPrinter(Printer p)
	{
		this.p = p;
	}
	public void run()
	{
		p.printDocument(document);
	}
}
class Second extends Thread
{
	private String document;
	private Printer p;
	void setDocument(String document)
	{
		this.document = document;
	}
	void setPrinter(Printer p)
	{
		this.p = p;
	}
	public void run()
	{
		p.printDocument(document);
	}
}
public class PrintingJob{
	public static void main(String x[])throws Exception
	{
		Printer p = new Printer();
		
		First firstThread = new First();
		firstThread.setName("First");
		firstThread.setDocument("First.pdf");
		firstThread.setPrinter(p);
		firstThread.start();
		
		Second secThread = new Second();
		secThread.setName("Second");
		secThread.setDocument("Second.pdf");
		secThread.setPrinter(p);
		secThread.start();
	}
}