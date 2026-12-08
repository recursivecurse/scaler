package javaIO;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileIO {

    public static void main(String[] args) throws IOException {

        // 1. Reading file using FileInputStream (raw bytes — same as System.in)
        String filePath = "/Users/aditya.mishra/Desktop/personal/scaler/practice/backend_lld1/backend_lld/src/javaIO/sample.txt";
        FileInputStream fis = new FileInputStream(filePath);

        int data;
        
        while ((data = fis.read()) != -1) {
            System.out.print((char) data);
        }
        fis.close();

        System.out.println("\n---");

        // 2. Reading file using BufferedReader (line by line — same as console BufferedReader)
        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();

        System.out.println("\n---");

        // 3. Writing to file using FileOutputStream (raw bytes — same as System.out)
        FileOutputStream fos = new FileOutputStream(filePath.replace("sample.txt", "output.txt"));
        byte[] msg = "written using FileOutputStream\n".getBytes();
        fos.write(msg);
        fos.close();

        // 4. Writing to file using PrintWriter (same as PrintWriter with System.out)
        PrintWriter pw = new PrintWriter(new FileWriter(filePath.replace("sample.txt", "output.txt"), true)); // true = append
        pw.println("written using PrintWriter");
        pw.printf("name: %s, age: %d%n", "Aditya", 25);
        pw.close();

    }
}
