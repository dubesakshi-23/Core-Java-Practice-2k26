public class StringMethods{
	public static void main(String x[]){
		
		//concat()
		String s1 = "good";
		System.out.println("hashCode of s1 : "+System.identityHashCode(s1)); //622488023
		String s2 = "bad";
		String s3 = s1.concat(s2);
		s1 = s1.concat(s2);	//returns new String
		System.out.println("concat : "+s3);	//goodbad
		System.out.println("concat : "+s1);	//goodbad
		System.out.println("hashCode of s1 : "+System.identityHashCode(s1));	//2124308362
		
		//toUpperCase() , toLowerCase()
		String str = s1.toUpperCase();
		System.out.println("\ntoUpperCase : "+str+"\t"+System.identityHashCode(str));
		str = s1.toLowerCase();
		System.out.println("\ntoLowerCase : "+str+"\t"+System.identityHashCode(str));
		
		//trim()
		String s = "         Good..    ";
		String res = s.trim();
		System.out.println("\ntrim : "+res);
		
		//endsWith()
		String ss = "good morning India..";
		boolean b = ss.endsWith("dia..");
		if(b)
		{
			System.out.println("\nString endsWith dia..");
		}
		else{
			System.out.println("\nString not endsWith dia..");
		}
		
		//startsWith()
		b = ss.startsWith("good");
		if(b){
			System.out.println("\nString startsWith good");
		}
		else{
			System.out.println("\nString not startsWith good");
		}
		
		//split()
		String emails = "ak@gmail.com,abc@gmail.com,cv@gmail.com";
		String words[] = emails.split(",");
		for(int i=0;i<words.length;i++)
		{
			System.out.println(words[i]);
		}
		
		//substring()
		String newSubString = ss.substring(5,12);
		System.out.println("substring : "+newSubString); //morning
		newSubString = ss.substring(6);
		System.out.println("substring : "+newSubString);  //orning India..
		
		//indexOf()
		int ind = ss.indexOf("morning");
		if(ind != -1){
			System.out.println("data found at index "+ind);// 5
		}
		else{
			System.out.println("data not found.");
		}
	}
}