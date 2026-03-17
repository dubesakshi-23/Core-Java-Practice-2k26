//Transport Management System

import java.util.*;
class Vehical
{
	private String model;
	private String registrationNumber;
	private double speed;
	private double fuelCapacity;
	private double fuelConsumption;
	
	Vehical(String model,String rno,double speed,double fuelCapacity,double fuelConsumption)
	{
		this.model = model;
		this.registrationNumber = rno;
		this.speed = speed;
		this.fuelCapacity = fuelCapacity;
		this.fuelConsumption = fuelConsumption;
	}
	
	//Getters and Setters
	
	public void setModel(String model)
	{
		this.model = model;
	}
	public String getModel()
	{
		return model;
	}
	public void setRegistrationNumber(String rno)
	{
		registrationNumber = rno;
	}
	public String getRegistrationNumber()
	{
		return registrationNumber;
	}
	public void setSpeed(double speed)
	{
		this.speed = speed;
	}
	public double getSpeed()
	{
		return speed;
	}
	public void setFuelCapacity(double fuelCapacity)
	{
		this.fuelCapacity = fuelCapacity;
	}
	public double getFuelCapacity()
	{
		return fuelCapacity;
	}
	public void setFuelConsumption(double fuelConsumption)
	{
		this.fuelConsumption = fuelConsumption;
	}
	public double getFuelConsumption()
	{
		return fuelConsumption;
	}
	
	// Calculate fuel needed
    public double fuelNeeded(double distance){
        return distance / fuelConsumption;
    }

    // Calculate distance covered
    public double distanceCovered(double time){
        return speed * time;
    }

    // Display details
    public void display(){
        System.out.println("Model: " + model);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Capacity: " + fuelCapacity + " liters");
        System.out.println("Fuel Consumption: " + fuelConsumption + " km/l");
    }
}
class Truck extends Vehical
{
	private double cargoWeightLimit;
	
	Truck(String model,String rno,double speed,double fuelCapacity,double fuelConsumption,double cargoWeightLimit)
	{
        super(model, rno, speed, fuelCapacity, fuelConsumption);
        this.cargoWeightLimit = cargoWeightLimit;
    }
	
	//overriden display
	public void display()
	{
		super.display();
		System.out.println("Cargo Weight Limit: "+cargoWeightLimit+" kg");
	}
}
class Bus extends Vehical
{
	private int numberOfPassengers;
	
	Bus(String model,String rno,double speed,double fuelCapacity,double fuelConsumption,int numberOfPassengers)
	{
        super(model, rno, speed, fuelCapacity, fuelConsumption);
		this.numberOfPassengers = numberOfPassengers;
	}
	
	//Getters and Setters
	public void setNumberOfPassengers(int numberOfPassengers)
	{
		this.numberOfPassengers = numberOfPassengers;
	}
	
	//overriden display
	public void display()
	{
		super.display();
		System.out.println("Number of Passengers: " + numberOfPassengers);
	}
}
public class Transport
{
	public static void main(String x[])
	{
		Truck t = new Truck("Tata 407", "MH12AB1234", 80, 120, 8, 5000);
		
		//t.setFuelCapacity(150);
		// Truck operations
        System.out.println("----- TRUCK DETAILS -----\n");
        System.out.println("Fuel Needed for 500 km: " + t.fuelNeeded(500) + " liters");
        System.out.println("Distance Covered in 5 hrs: " + t.distanceCovered(5) + " km");
        t.display();
		
		Bus b = new Bus("Volvo B9R", "MH14XY5678", 60, 200, 5, 50);
		
		// Bus operations
		System.out.println("\n----- BUS DETAILS -----\n");
        System.out.println("Fuel Needed for 500 km: " + b.fuelNeeded(500) + " liters");
        System.out.println("Distance Covered in 5 hrs: " + b.distanceCovered(5) + " km");
        b.display();
	}
}