//Tight Coupling example1

class Ram
{
	void identity()
	{
		System.out.println("Father of Sham & Ghansham.\nFriend of Krushna.");
	}
}
class Sham extends Ram
{
	void identity()
	{
		System.out.println("I am Sham.");
	}
}
class Ghansham extends Ram
{
	void identity()
	{
		System.out.println("I am Ghansham.");
	}
}
class Krushna
{
	void event(Sham s)
	{
		s.identity();
	}
	void event(Ghansham g)	//overloading
	{
		g.identity();
	}
}
public class TCouplingEx
{
	public static void main(String x[])
	{
		Krushna k = new Krushna();
		Sham s = new Sham();
		k.event(s);
		
		Ghansham g = new Ghansham();
		k.event(g);
	}
}