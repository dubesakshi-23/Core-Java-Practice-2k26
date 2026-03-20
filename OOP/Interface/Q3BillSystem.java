//Q3. Create a system to calculate bills for different types of customers:
import java.util.Scanner;

abstract class Customer{
	String name;
	int customerId;
	
	Customer(String name, int customerId){
        this.name = name;
        this.customerId = customerId;
    }
	
	abstract double calculateBill(int units);
}
interface Discountable{
	double applyDiscount(double bill);
}
class ResidentialCustomer extends Customer implements Discountable
{
	ResidentialCustomer(String name, int id){
        super(name, id);
    }

    public double calculateBill(int units){
        double bill = units * 5;
        return applyDiscount(bill);
    }

    public double applyDiscount(double bill){
        return bill - (bill * 0.05);
    }
}
class CommercialCustomer extends Customer implements Discountable
{
	CommercialCustomer(String name, int id){
        super(name, id);
    }

    public double calculateBill(int units){
        double bill = units * 8;
        return applyDiscount(bill);
    }

    public double applyDiscount(double bill){
        return bill - (bill * 0.08);
    }
}
class IndustrialCustomer extends Customer
{
	IndustrialCustomer(String name, int id){
        super(name, id);
    }

    public double calculateBill(int units){
        double bill;

        if (units <= 100) {
            bill = units * 10;
        } else {
            bill = (100 * 10) + ((units - 100) * 12);
        }

        return bill;
    }
}

public class Q3BillSystem{
    public static void main(String[] x){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Customer Name:");
        String name = sc.nextLine();

        System.out.println("Enter Customer ID:");
        int id = sc.nextInt();

        System.out.println("Select Customer Type:");
        System.out.println("1. Residential");
        System.out.println("2. Commercial");
        System.out.println("3. Industrial");

        int choice = sc.nextInt();

        System.out.println("Enter Units:");
        int units = sc.nextInt();

        Customer c = null;

        switch (choice) {
            case 1:
                c = new ResidentialCustomer(name, id);
                break;
            case 2:
                c = new CommercialCustomer(name, id);
                break;
            case 3:
                c = new IndustrialCustomer(name, id);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        double finalBill = c.calculateBill(units);

        System.out.println("\nCustomer: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Final Bill: Rs." + finalBill);
    }
}