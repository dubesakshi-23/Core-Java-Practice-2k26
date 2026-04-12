import java.util.*;
class Employee
{  private int id;
   private String name;
   private long sal;
   
   public Employee(){
   }
   public Employee(String name,int id,long sal)
   {  this.name=name;
      this.id=id;
	  this.sal=sal;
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
   public void setSal(long sal)
   { this.sal=sal;
   }
   public long getSal()
   { return sal;
   }
}
public class GenericsApp
{   public static void main(String x[])
	{
	    ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee("ABC",1,10000L));
		al.add(new Employee("MNO",2,20000L));
		al.add(new Employee("PQR",3,30000L));
		al.add(new Employee("STV",4,40000L));
		
		System.out.println("Display data");
		for(Employee e:al)
		{ System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
		}
	}
} 
