//Vehicle Insurance System

import java.util.Scanner;
class Vehicle
{
	String brand;
	String model; 
	double basePrice;
	
	Vehicle(String brand,String model,double basePrice)
	{
		this.brand = brand;
		this.model = model;
		this.basePrice = basePrice;
	}
	
	//method to calculate Premium
	double calculatePremium()
	{	return basePrice * 0.05;
	}
	
	void display() 
	{  System.out.println("Brand: " + brand + ", Model: " + model);
    }
}
class Car extends Vehicle
{
	boolean hasAirbags;
	
	Car(String brand,String model,double basePrice,boolean hasAirbags)
	{
		super(brand,model,basePrice);
		this.hasAirbags = hasAirbags;
	}
	
	//premium increases by 12% if the car has airbags, otherwise 5%
	double calculatePremium()
	{	double premium = super.calculatePremium();
		if(hasAirbags){
			premium += basePrice * 0.12;
		}
		else{
			premium += basePrice * 0.05;
		}
		return premium;
	}
}
class Bike extends Vehicle
{
	boolean hasABS;
	
	Bike(String brand,String model,double basePrice,boolean hasABS)
	{
		super(brand,model,basePrice);
		this.hasABS = hasABS;
	}
	
	//premium increases by 8% if bike has ABS, otherwise 3%
	double calculatePremium()
	{	double premium = super.calculatePremium();
		if(hasABS){
			premium += basePrice * 0.08;
		}
		else{
			premium += basePrice * 0.03;
		}
		return premium;
	}
}
public class VISApp
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);

        Vehicle[] v = new Vehicle[5];

        // Input for 5 vehicles
        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter type (1-Car, 2-Bike): ");
            int type = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter Model: ");
            String model = sc.nextLine();

            System.out.print("Enter Base Price: ");
            double basePrice = sc.nextDouble();

            if (type == 1) {
                System.out.print("Has Airbags? (true/false): ");
                boolean airbags = sc.nextBoolean();
                v[i] = new Car(brand, model, basePrice, airbags);
            } else {
                System.out.print("Has ABS? (true/false): ");
                boolean abs = sc.nextBoolean();
                v[i] = new Bike(brand, model, basePrice, abs);
            }
        }
		// Find vehicle with highest premium
		double maxPremium = 0;
		int index = 0;
		for(int i=0;i<5;i++)
		{
			double premium = v[i].calculatePremium();
			if(premium > maxPremium)
			{
				maxPremium = premium;
				index = i;
			}
		}
		// Display result
        System.out.println("\nVehicle with Highest Premium:");
        v[index].display();
        System.out.println("Premium: " + maxPremium);
	}
}