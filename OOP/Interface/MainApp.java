interface InterfaceApp
{
	int a = 5;	//public static final int a;
	void show(); //public abstract void show();
	//protected void show(); // error: modifier protected not allowed here
	
	class Demo implements InterfaceApp{
		public void show(){
			System.out.println("I am show() in demo");
		}
	}
	interface A extends InterfaceApp{
		void display();
	}
	
	class B implements A {
    public void display() {
        System.out.println("I am display() in B");
    }

    public void show() {
        System.out.println("I am show() in B");
    }
}
}
public class MainApp{
	public static void main(String x[]){
		//Demo d = new Demo(); //error
		InterfaceApp.Demo d = new InterfaceApp.Demo(); //define using interface name bcz class is inside interface
		d.show();
		
		InterfaceApp.B b = new InterfaceApp.B();
        b.show();
        b.display();
	}
}
