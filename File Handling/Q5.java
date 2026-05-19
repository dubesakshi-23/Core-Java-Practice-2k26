//Q5. Write a Java program to count how many lines are present in students.txt.

import java.io.*;

public class Q5 {

    public static void main(String x[]) throws Exception {

        FileReader fr = new FileReader("students.txt");

        BufferedReader br = new BufferedReader(fr);

        int count = 0;

        String line;

        // read line until file ends
        while ((line = br.readLine()) != null) {

            count++;
        }

        br.close();

        System.out.println("Total lines present in file : " + count);
    }
}