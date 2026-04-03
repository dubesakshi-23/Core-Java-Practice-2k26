import java.util.*;

public class StackExample {
    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Stack: " + s); //Stack: [10, 20, 30, 40]

        int pos1 = s.search(40);
        int pos2 = s.search(20);
        int pos3 = s.search(100);

        System.out.println("Position of 40: " + pos1); //1
        System.out.println("Position of 20: " + pos2); //3
        System.out.println("Position of 100: " + pos3); //-1
		
		s.pop(); //remove top ele = 40
		System.out.println("Stack after pop: "+s); //Stack after pop: [10, 20, 30]
		
		System.out.println(s.peek()); //return top ele not remove //30
		
		boolean b = s.empty();  //false
		System.out.println("isEmpty: "+b);
		
    }
}