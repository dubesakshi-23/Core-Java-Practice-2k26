//protected access modifier
//same class + same package + same package(child) + diff. package(child)

class Father
{
	protected int land = 100;
	
}
class Son extends Father {
    void show() {
        System.out.println(land); // accessible
    }
}
public class Son1
{
	public static void main(String x[])
	{
		//Father f = new Father();
		//System.out.println(f.land); //accessible
		
		Son s = new Son();
        s.show(); //accessible
	}
}