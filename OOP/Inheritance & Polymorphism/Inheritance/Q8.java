/*
8. Question:
 Create base class Product with fields id, name, and basePrice.
LuxuryProduct adds 20% tax.

EssentialProduct adds 5% tax.
 Write a program to print final price using polymorphism.

Explanation:
 Tests inheritance where logic changes depending on product type.
*/

class Product
{
    int id;
    String name;
    double basePrice;

    Product(int id, String name, double basePrice)
    {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    double calculatePrice()
    {
        return basePrice;
    }
}

class LuxuryProduct extends Product
{
    LuxuryProduct(int id, String name, double basePrice)
    {
        super(id, name, basePrice);
    }

    double calculatePrice()
    {
        double tax = basePrice * 0.20;   // 20% tax
        return basePrice + tax;
    }
}

class EssentialProduct extends Product
{
    EssentialProduct(int id, String name, double basePrice)
    {
        super(id, name, basePrice);
    }

    double calculatePrice()
    {
        double tax = basePrice * 0.05;   // 5% tax
        return basePrice + tax;
    }
}

public class Q8
{
    public static void main(String[] args)
    {
        Product p1 = new LuxuryProduct(101, "Perfume", 2000);
        Product p2 = new EssentialProduct(102, "Milk", 100);

        System.out.println("Luxury Product Final Price: " + p1.calculatePrice());
        System.out.println("Essential Product Final Price: " + p2.calculatePrice());
    }
}