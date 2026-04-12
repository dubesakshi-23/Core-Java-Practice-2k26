import java.util.*;
public class SBuffApp{
	public static void main(String x[]){
		StringBuffer sb = new StringBuffer();
		System.out.println(sb+"\t"+sb.capacity()+"\t"+System.identityHashCode(sb));//	16	622488023
		
		sb = new StringBuffer("good");
		System.out.println(sb+"\t"+sb.capacity()+"\t"+System.identityHashCode(sb));//good	20	622488023
	}
}