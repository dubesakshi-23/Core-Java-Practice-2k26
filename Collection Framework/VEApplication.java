import java.util.*;
class Employee
{  private int id;
   private String name;
   private int sal;
   
   public Employee()
   {
   }
   public Employee(String name,int id,int sal)
   { this.name=name;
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
   public void setSal(int sal)
   { this.sal=sal;
   }
   public int getSal()
   { return sal;
   }
   
}
public class VEApplication
{
    public static void main(String x[])
	{
	  Vector v= new Vector();
	  Employee emp1 = new Employee("A",1,10000);
	  Employee emp2 = new Employee("B",2,20000);
	  Employee emp3 = new Employee("C",3,50300);
	  
	  //adding objects to Vector Collection
	  v.add(emp1);
	  v.add(emp2);
	  v.add(emp3);
	  
	  //Traversing Collection
	  Iterator i= v.iterator();
	  while(i.hasNext()){
	   Object obj = i.next();
	   Employee e=(Employee)obj; //
	   System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
	  }
	  
	}
}
