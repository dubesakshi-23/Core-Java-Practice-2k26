interface A{
	//void show();
	default void show(){
		System.out.println("A show()");
	}
}
interface B{
	//void show();
	default void show(){
		System.out.println("B show()");
	}
}
interface C{
	//void show();
	default void show(){
		System.out.println("C show()");
	}
}
class D implements A,B,C{
	public void show(){	//abstract method must be implemented as a public
		System.out.println("Hello ");
		A.super.show();
		B.super.show(); //super ref. use to call only default interface methods
	}
}
public class INF{
	public static void main(String x[]){
		D d = new D();
		d.show();
	}	
}