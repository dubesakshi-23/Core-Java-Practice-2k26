class A extends Thread{
	public void run(){
		try{
			for(int i=1; i<=5; i++){
				System.out.println("A is "+i);
				Thread.sleep(500);
			}
		}
		catch(Exception e){}
	}
}
class B extends Thread{
	public void run(){
		try{
			for(int i=1; i<=5; i++){
				System.out.println("B is "+i);
				Thread.sleep(500);
			}
		}
		catch(Exception e){}
	}
}
class C extends Thread{
	public void run(){
		try{
			for(int i=1; i<=5; i++){
				System.out.println("C is "+i);
				Thread.sleep(500);
			}
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
public class TPriority{
	public static void main(String x[])throws Exception{
		A a = new A();
		B b = new B();
		C c = new C();
		
		a.setPriority(Thread.MIN_PRIORITY);
		b.setPriority(Thread.MAX_PRIORITY);
		c.setPriority(Thread.NORM_PRIORITY);
		a.start();
		b.start();
		c.start();
	}
}