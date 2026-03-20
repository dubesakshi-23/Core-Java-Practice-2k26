interface InterfaceApp
{
	int a = 5;	//public static final int a;
	void show(); //public abstract void show();
	//protected void show(); // error: modifier protected not allowed here
	
	class Demo implements InterfaceApp{
		
	}
}
