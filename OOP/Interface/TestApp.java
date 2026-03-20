interface A {
    default void show() {
        System.out.println("A");
    }
}

interface B {
    default void show() {
        System.out.println("B");
    }
}

class Test implements A, B {
	/*public void show() {
        System.out.println("Resolved"); 
    }*/
	public void show() {
        A.super.show();   B.super.show();	// op: A B
		//super.show();	// error: cannot find symbol
    }
}
class TestApp{
	public static void main(String x[]){
		Test t = new Test();
		t.show();
	}
}