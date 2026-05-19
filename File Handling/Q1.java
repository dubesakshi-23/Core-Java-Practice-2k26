//Q1. Write a Java program to create a text file named info.txt and write the message "Welcome to Java File Handling" into it.

import java.io.*;
public class Q1{
	public static void main(String x[])throws Exception{
		File f = new File("D:\\JAVA Practice 2026\\Core-Java-Practice-2k26\\File Handling\\info.txt");
		
		if(f.createNewFile()){
			System.out.println("File created successfully...");
        } else {
                System.out.println("File already exists...");
        }
		FileWriter fw = new FileWriter(f,true); //append mode
		fw.write("\nLets learn about Java File Handling");
		fw.close();
		System.out.println("Data written successfully...");
	}
}