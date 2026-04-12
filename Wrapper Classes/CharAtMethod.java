public class CharAtMethod{
	public static void main(String x[]){
		String str = "good";
		int len = str.length();
		for(int i=0;i<len;i++){
			char ch = str.charAt(i);
			System.out.printf("str[%d] -> %c\n",i,ch);
		}
	}
}