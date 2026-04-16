public class AnonymousInClass
{
	public static void main(String x[])
	{
		Thread t = new Thread(){
			public void run()
			{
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
		};
		t.start();
	}
}