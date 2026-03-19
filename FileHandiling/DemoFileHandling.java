package FileHandiling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class DemoFileHandling {
  public static void main(String[] args) {
    // try {
    //   FileWriter file = new FileWriter("sample.txt");
    //   file.write("Hello charan");
    //   file.close();

    //   FileReader read = new FileReader("sample.txt");
    //   int ch;
    //   while ((ch = read.read()) != -1) {
    //     System.out.print((char) ch);
    //   }
    //   System.out.println();
    //   read.close();
    //   System.out.println("File is created successfully ");
    // } catch (IOException e) {
    //   System.out.println("Error exception " + e);
    // }
    


    try{
      BufferedWriter bw = new BufferedWriter(new FileWriter("demo.txt"));
      bw.write("Hello Charan ");
      bw.newLine();
      bw.write("How are you Charan");
      bw.close();
      
      BufferedReader br = new BufferedReader(new FileReader("demo.txt"));
      String result;
      
      while ((result = br.readLine()) != null) {
        System.out.println(result);
      }

      br.close();
      System.out.println("Successfull Created");

    }
    catch(IOException e){
      System.out.println("Exception Handling Error "+e);
    }











  }

}
