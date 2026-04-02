import java.util.*;

public class Demo1 {
    public static void main(String[] args) {
        Vector v = new Vector(5,2); // initial capacity = 10, increment = 10

        System.out.println("Initial Capacity: " + v.capacity());

        for (int i = 1; i <= 6; i++) {
            v.add(i);
        }
		System.out.print(v+"\t");
        System.out.println("\nCapacity after adding 11 elements: " + v.capacity()); //7
    }
}