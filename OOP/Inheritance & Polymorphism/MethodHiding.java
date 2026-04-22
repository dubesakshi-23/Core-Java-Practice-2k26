class S{
	static void show(){
		System.out.println("I am S");
	} 
}
class X extends S{
	static void show(){
		System.out.println("I am X");
	} 
}
public class MethodHiding{
	public static void main(String x[]){
		S s = new X();
		s.show();
	}
}