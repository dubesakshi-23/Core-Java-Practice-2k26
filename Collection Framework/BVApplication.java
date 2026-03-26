//Example: WAP to create Vector and store 5 Book in it and search book by using its id
import java.util.*;
class Book
{
  private int id;
  private String name;
  private String author;
  
  public Book(){
  }
  public Book(int id,String name,String author)
  {  this.id=id;
     this.name=name;
	 this.author=author;
  }
  public void setId(int id)
  { this.id=id;
  }
  public int getId()
  { return id;
  }
  public void setName(String name)
  { this.name=name;
  }
  public String getName()
  { return name;
  }
  public void setAuthor(String author)
  { this.author=author;
  }
  public String getAuthor()
  { return author;
  }
}
public class BVApplication
{
    public static void main(String x[])
	{  Scanner xyz  = new Scanner(System.in);
	   Vector v = new Vector();
	   Book b1[] = new Book[5]; //array of ref.
	   
	   for(int i=0;i<b1.length;i++)
	   {
			System.out.println("Enter name author and id");
			String name=xyz.nextLine();
			String author=xyz.nextLine();
			int id=xyz.nextInt();
			xyz.nextLine();
			
			b1[i] = new Book(id,name,author); //array of obj.
			
			v.add(b1[i]);
	   }
	   System.out.println("Display Book Details..");
	   
	   Iterator i = v.iterator();
	   while(i.hasNext())
	   {		//class Product extends Object //default parent
		   Object obj = i.next(); //every time we get data from collection in the form of object //we nee to cast it 
		   Book b = (Book)obj;	   //down casting while data fetching converting Perent to child
		   System.out.println(b.getId()+"\t"+b.getName()+"\t"+b.getAuthor());
	   }
	   System.out.println("Enter id for search book");
	   int searchKey=xyz.nextInt();
		  i= v.iterator();
		  
		while(i.hasNext())
		{
		    Object obj = i.next();
			Book b=(Book)obj;
			if(searchKey==b.getId())
			{ 	System.out.println(b.getId()+"\t"+b.getName()+"\t"+b.getAuthor());
			}
		}
	}
}	

