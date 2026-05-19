//Q3. Write a Java program to store 5 student names into a file named students.txt.

import java.io.*;
import java.util.*;

public class Q3{
	public static void main(String x[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		BufferedWriter bw = new BufferedWriter(new FileWriter("students.txt"));

		System.out.println("enter no. of students:");
		int n = sc.nextInt();
		sc.nextLine();
		for(int i=0; i<n; i++){
			System.out.println("Enter name of student " + (i+1) + " :");
			String name = sc.nextLine();
			bw.write(name);
			bw.newLine();
		}
		bw.close();
		System.out.println("Data stored successfully...");
	}
}