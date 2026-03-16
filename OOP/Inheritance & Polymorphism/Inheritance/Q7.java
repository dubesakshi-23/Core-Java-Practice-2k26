/*
7. Question:
 Create a class Ticket with method calculatePrice().
MovieTicket has 18% GST.


BusTicket has 5% GST.
 Print ticket price including tax using overridden methods.


Explanation:
 Tests method overriding with percentage-based calculations.
*/

class Ticket
{
	float p;
	Ticket(float price)
	{
		p = price;
	}
	
	float calculatePrice()
	{
		return p;
	}
}
class MovieTicket extends Ticket
{
	MovieTicket(float price)
	{
		super(price);
	}
	float calculatePrice()
	{
		float gst = p * 0.18f;
		return p + gst;
	}
}
class BusTicket extends Ticket
{
	BusTicket(float price)
	{
		super(price);
	}
	float calculatePrice()
	{
		float gst = p * 0.05f;
		return p + gst;
	}
}
public class Q7
{
	public static void main(String x[])
	{
		Ticket t1 = new MovieTicket(200);
        Ticket t2 = new BusTicket(200);

        System.out.println("Movie Ticket Price with GST: " + t1.calculatePrice());
        System.out.println("Bus Ticket Price with GST: " + t2.calculatePrice());
	}
}