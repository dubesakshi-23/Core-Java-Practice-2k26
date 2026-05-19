//Q4. Write a Java program to add a new student name into the existing file students.txt without deleting old data.

import java.io.*;
import java.util.*;

public class Q4{
	public static void main(String x[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt",true));

		System.out.println("enter no. of new students:");
		int n = sc.nextInt();
		sc.nextLine();
		for(int i=0; i<n; i++){
			System.out.println("Enter name of student " + (i+1) + " :");
			String name = sc.nextLine();
			bw.write(name);
			bw.newLine();
		}
		bw.close();
		System.out.println("New data stored successfully...");
	}
}