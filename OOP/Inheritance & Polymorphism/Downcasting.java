class A {
    void show() {
        System.out.println("I am A");
    }
}

class B extends A {
    void display() {
        System.out.println("I am B");
    }
}

public class Downcasting {
    public static void main(String[] args) {

        A a = new B();   // upcasting

        // Downcasting
        B b = (B) a;

        b.display();  // child-specific method
        b.show();     // inherited method
    }
}