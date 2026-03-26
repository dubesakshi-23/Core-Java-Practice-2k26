//Object class Array

public class ObjArray{
	public static void main(String x[]){
		Object obj[] = new Object[7];
		obj[0] = false;
		obj[1] = 2;
		obj[2] = 'A';
		obj[3] = null;
		obj[4] = 34.45f;
		obj[5] = "this is Object class.";
		obj[6] = new java.util.Date();
		
		for(int i=0; i<obj.length; i++){
			System.out.println(obj[i]);
		}
	}	
}