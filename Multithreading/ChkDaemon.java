class A extends Thread{
	public void run(){
		if(Thread.currentThread().isDaemon())
		{	System.out.println("Daemon Thread");
		}
		else{
			System.out.println("User Thread");
		}
	}
}
public class ChkDaemon{
	public static void main(String x[]){
		A a1 = new A();
		A a2 = new A();
		A a3 = new A();
		
		a1.start();
		a2.setDaemon(true);
		a2.start();
		a3.start();
	}
}