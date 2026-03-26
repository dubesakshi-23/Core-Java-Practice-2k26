import java.util.*;
class Product 
{  private int id;
   private String name;
   private int price;
   public Product(){
   }
   public Product(String name,int id,int price)
   { this.name=name;
     this.id=id;
	 this.price=price;
   }
   public void setId(int id)
   {  this.id=id;
   }
   public int getId()
   { return id;
   }
   public void setName(String name)
   { this.name=name;
   }
   public String getName(){
	     return name;
   }
   public void setPrice(int price)
   { this.price=price;
   }
   public int getPrice()
   { return price;
   }
}
public class PFAPP
{
	  public static void main(String x[])
	  {
		 Vector v = new Vector();
		 v.add(new Product("ABC",1,10000));
		 v.add(new Product("MNO",2,20000));
		 v.add(new Product("PQR",3,30000));
		 v.add(new Product("STV",4,40000));
		 v.add(new Product("XYZ",5,50000));
		 
	      for(Object obj:v)
		  {  Product p =(Product)obj; //down cast => converting parent obj into child obj
		  System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
		  }			  
	  }
}
