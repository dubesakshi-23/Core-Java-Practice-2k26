/*
6. Question:
 Create a base class Order with fields orderId and amount.
Subclass CODOrder adds a fixed delivery charge of ₹50.


Subclass OnlinePaymentOrder adds no delivery charge but gives 5% cashback.
 Write a program to calculate the final bill amount using overridden methods.


Explanation:
 Tests overriding with additional logic and conditional calculations in subclasses.
*/

class Order
{
	int oid;
	float amount;
	
	Order(int id,float amt)
	{
		oid = id;
		amount = amt;
	}
	
	float finalBill()
	{
		return amount;
	}
	
	void displayBill()
	{
		System.out.println("Order ID: " + oid);
        System.out.println("Final Bill: " + finalBill());
	}
}
class CODOrder extends Order
{
	CODOrder(int id,float amt)
	{
		super(id,amt);
	}
	
	float finalBill()
	{
		return amount + 50;
	}
}
class OnlinePaymentOrder extends Order
{
	OnlinePaymentOrder(int id,float amt)
	{
		super(id,amt);
	}
	
	float finalBill()
	{
		float chashback = amount * 0.05f;
		return amount - chashback;
	}
}
public class Q6
{
	public static void main(String x[])
	{
		CODOrder c = new CODOrder(101,1000);
		System.out.println("\nCOD Order:");
		c.displayBill();
		
		OnlinePaymentOrder o = new OnlinePaymentOrder(102,1000);
		System.out.println("\nOnline Payment Order:");
		o.displayBill();
	}
}
