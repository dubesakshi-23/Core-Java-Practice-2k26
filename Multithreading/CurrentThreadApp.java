public class CurrentThreadApp
{
	public static void main(String x[])
	{
		Thread t = Thread.currentThread();
		String tname = t.getName();
		System.out.println("Thread name: "+tname); //main
		System.out.println("Thread priority: "+t.getPriority()); // 5
	}
}