/*WAP to extract digit from string and calculate its sum
input: abc123mno456pqr
output: 1+2+3+4+5+6 = 21
*/

public class SBexample{
	public static void main(String x[]){
		String s = "abc123mno456pqr";
		char ch[] = s.toCharArray();
		int sum=0;
		
		for(char c:ch)
		{	System.out.print(c+" ");
			if(c>=48 && c<=57)
			{
				sum += (int)c-48;	//1 2 3 4 5 6
			}
		}
		System.out.println("\nSum: "+sum);	//21
	}
}