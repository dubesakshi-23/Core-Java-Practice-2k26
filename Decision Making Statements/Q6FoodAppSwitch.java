/*Q6. Create a Java program to simulate a basic food ordering system using switch:
	 1: Burger
	 2: Pizza
	 3: Pasta
	 4: Sandwich
	 Display the price for the selected item.
	Explanation:
		Switch on food item number. Print item name and price. Default for invalid selection.
*/

import java.util.*;
public class Q6FoodAppSwitch
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("***Food Ordering System***");
		int ch;
		
		do{
			System.out.println("Choose Food here is the Menu...");
			System.out.println("1. Burger");
			System.out.println("2. Pizza");
			System.out.println("3. Pasta");
			System.out.println("4. Sandwich");
			System.out.println("5. Exit");
			
			System.out.println("enter choice:");
			ch = sc.nextInt();
			
			switch(ch)
			{
				case 1: System.out.println("Item name = Burger");
						System.out.println("Price = 100Rs.");
						break;
				case 2: System.out.println("Item name = Pizza");
						System.out.println("Price = 90Rs.");
						break;
				case 3: System.out.println("Item name = Pasta");
						System.out.println("Price = 100Rs.");
						break;
				case 4: System.out.println("Item name = Sandwich");
						System.out.println("Price = 120Rs.");
						break;
				case 5: System.out.println("Exiting...");
						break;
				default : System.out.println("Invalid Choice...");		
			}
		}while(ch!=5);
	}
}