//Q2. Animal Sound System – Abstract Behavior

import java.util.*;
abstract class Animal{
	
	abstract void sound();
	abstract String category(); 
}
class Dog extends Animal{
	
	void sound(){
		System.out.print("Bark");
	}
	String category(){
		return "Pet";
	}
}
class Lion extends Animal{
	
	void sound(){
		System.out.print("Roar");
	}
	String category(){
		return "Wild";
	}
}
class Snake extends Animal{
	
	void sound(){
		System.out.print("Hiss");
	}
	String category(){
		return "Reptile";
	}
}
public class Q2Animal{
	public static void main(String x[]){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many animals:");
		int n = sc.nextInt();
		Animal a[] = new Animal[n];
		
		for(int i = 0; i < n; i++)
		{
			System.out.println("\nChoose Animal :");
			System.out.println("1.Dog");
			System.out.println("2.Lion");
			System.out.println("3.Snake");
			
			int ch = sc.nextInt();
			
			if(ch == 1){
				a[i] = new Dog();	//runtime object creation
			}
			else if(ch == 2){
				a[i] = new Lion();
			}
			else if(ch == 3){
				a[i] = new Snake();
			}
			else{
				System.out.println("Invalid choice");
				i--;
				continue;
			}
			System.out.print("Sound: ");
			a[i].sound();
			System.out.println(" | Category: " + a[i].category());	
		}	
		int cnt=0; 
		for(Animal an : a)
		{	
			String cat = an.category();
			if(cat.equals("Pet")){
				cnt++;
			}
		}
		System.out.println("\nTotal Pets: " + cnt);
	}
}