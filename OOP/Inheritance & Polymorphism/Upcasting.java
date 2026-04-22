class A{
	void show(){
		System.out.println("I am A");
	} 
}
class B extends A{
	void show(){
		System.out.println("I am B");
	} 
}
public class Upcasting{
	public static void main(String x[]){
		A a = new B(); //upcasting
		a.show();
	}
}