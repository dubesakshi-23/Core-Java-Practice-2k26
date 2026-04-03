import java.util.*;
class Product
{
	private int id;
    private String name;
    private int price;
	
	public Product(){}
	public Product(int id,String name,int price)
	{
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	///setters nd getters
	
	public void setId(int id){
		this.id = id;
	}
	public int getId(){
		return id;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return name;
	}
	public void setPrice(int price){
		this.price = price;
	}
	public int getPrice(){
		return price;
	}
}
public class ProdPOJOApp{
	public static void main(String x[]){
		List l = new LinkedList();
		Product p1 = new Product(101,"prod1",200);
		Product p2 = new Product(102,"prod2",300);
		Product p3 = new Product(103,"prod1",400);
		
		p1.setPrice(15000);
	
		l.add(p1);
		l.add(p2);
		l.add(p3);
		
		for(Object obj:l) ///this is obj which cannot be converted to product so we need to down cast
		{
			Product p = (Product)obj;
			System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
		}
	}
}