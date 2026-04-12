import java.util.*;
public class SBuildApp{
	public static void main(String x[]){
		StringBuilder sb = new StringBuilder();
		System.out.println(sb+"\t"+sb.capacity()+"\t"+System.identityHashCode(sb));//	16	622488023
		
		sb = new StringBuilder("good");
		System.out.println(sb+"\t"+sb.capacity()+"\t"+System.identityHashCode(sb));//good	20	622488023
	}
}