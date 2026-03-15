class A{
	int pHead;
	void edu()
	{
		System.out.println("Both should be a doctor.");
	}
	int property(int total)
	{
		pHead = total/3;
		return pHead;
	}
}
class B extends A{
	int property(int total)
	{
		super.edu();
		System.out.println("Property distribution by parent A : "+super.property(3000)+" per head.");
		pHead = total/2;
		return pHead;
	}
}
class C extends A{
	void edu()
	{
		System.out.println("C want to become Dancer..."); //customize logic
	}
}
public class PropertyMOverriding{
	public static void main(String x[]){
		new C().edu();
		int res = new B().property(3000);
		System.out.println("Property distribution by child B : "+res+" per head.");
	}
}