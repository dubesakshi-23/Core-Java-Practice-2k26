interface A {
    void show(int x);  // only one abstract method => Functional Interface
}
class Demo implements A {
    public void show(int x) {
        System.out.println("Hello "+x);
    }
}

public class LambdaExp {
    public static void main(String[] args) {
		A a1 = new Demo(); //normal way
        a1.show(12);
		
		/* Lambda exp */
		
		A a = (x) -> {
            System.out.println("Hello Lambda "+x);
        };
        a.show(23);
    }
}