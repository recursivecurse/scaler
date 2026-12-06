package javaIO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        
        //Scanner
        // Scanner sc = new Scanner(System.in);
        // String ss = sc.nextLine();
        // Integer x = sc.nextInt();
        // String s = sc.next();

        // System.out.println(ss);
        // System.out.println(x);
        // System.out.println(s);

        InputStream consoleIn = System.in;
        
        //InputStream example
        // while(true){ 

        //     int data = consoleIn.read();
        //     System.out.println(data);
        // }


        //InputStreamReader can read UTF-16 
        // InputStreamReader consolReader = new InputStreamReader(consoleIn);
        // while(true){ 

        //     int data = consolReader.read();
        //     System.out.println(data);
        // }


    //    Buffered Reader

    //    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    //    String name = br.readLine();
    //    System.out.println(name);

    OutputStream consoleOut = System.out;
    byte[] msg = "hello there ".getBytes();
    consoleOut.write(msg);

    // PrintWriter — wraps OutputStream, gives you print/println/printf
    PrintWriter pw = new PrintWriter(System.out, true); // true = auto-flush
    pw.println("hello from PrintWriter");
    pw.printf("name: %s, age: %d%n", "Aditya", 25);
    pw.print("no newline here");


    }
    
}
