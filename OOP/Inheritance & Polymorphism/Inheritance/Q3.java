/*
3. Question:
 Create a base class Product with fields id, name, and price. Create subclasses Electronics (10% discount) and Clothing (20% discount).
 Write a program to calculate and print final prices after applying discounts.
Explanation:
 This tests constructor chaining and method overriding for price calculation.
*/

class Product
{
	int id;
	String name;
	float price;
	
	Product(int id,String name,float price)
	{
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	float calcFinalPrice()
	{
		return price;
	}
	
	void printDiscounts()
	{
		System.out.println("Prod id : "+id+"\nProd name : "+name+"\nProd Price with discount added : "+calcFinalPrice());
	}
}
class Electronics extends Product
{
	Electronics(int id,String name,float price)
	{
		super(id,name,price);
	}
	
	float calcFinalPrice()
	{
		float disc = price * 0.1f;
		return price - disc;
	}
}
class Clothing extends Product
{
	Clothing(int id,String name,float price)
	{
		super(id,name,price);
	}
	
	float calcFinalPrice()
	{
		float disc = price * 0.2f;
		return price - disc;
	}
}
public class Q3
{
	public static void main(String x[])
	{
		Electronics e = new Electronics(1,"TV",60000);
		e.printDiscounts();
		
		Clothing c = new Clothing(2,"Kurti",500);
		c.printDiscounts();
		
	}
}