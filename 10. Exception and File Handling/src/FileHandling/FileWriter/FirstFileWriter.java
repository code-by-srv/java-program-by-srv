package FileHandling.FileWriter;

import javax.imageio.IIOException;
import java.io.FileWriter;
import java.io.IOException;

public class FirstFileWriter {
    public static void main(String[] args)  {
        String fileName = "myFile.txt";
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("I am best java student");
            writer.flush();
            System.out.println("Successfully written to the file ");

        }catch (IOException excp){
            System.out.println("Exception occurred "+excp.getMessage());
        }
    }
}
/*
 Cresting FileWriter object in try bracket is called try-with-resources.
 If you create any resource in try() bracket then its java's responsibility
 to close or free the resources you have used, not yours.
 It is a try block that automatically closes resources (like files, connections,
  sockets, etc.) after usage.
 */