/*Q2. Write a Java program to read and display all content from the file info.txt.
Explanation
This program teaches how to open an existing file and read data from it line by line.
*/

import java.io.*;

public class Q2 {

    public static void main(String args[]) throws Exception {

        FileReader fr = new FileReader("D:\\JAVA Practice 2026\\Core-Java-Practice-2k26\\File Handling\\info.txt");

        BufferedReader br = new BufferedReader(fr);

        String line;

        while ((line = br.readLine()) != null) {

            System.out.println(line);
			Thread.sleep(200);
        }

        br.close();
    }
}