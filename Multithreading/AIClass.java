public class AIClass
{
	public static void main(String x[])
	{
		Runnable r ->{	//functional interface
				try{
					for(int i=1; i<=5; i++)
					{
						System.out.println("I is: "+i);
						Thread.sleep(1000);
					}
				}
				catch(Exception e){
					System.out.println(e);
				}
			}
		Thread t = new Thread(r);
		t.start();
	}
}