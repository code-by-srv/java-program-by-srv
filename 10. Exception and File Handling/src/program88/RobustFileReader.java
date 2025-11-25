package program88;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class RobustFileReader {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the name of file");
        String fileName = input.next();

        try(FileReader reader = new FileReader(fileName)){
            int read;
            while ((read = reader.read()) != -1){
                System.out.print((char) read);
            }

        }catch (FileNotFoundException excp){
            System.out.println("File not found: "+fileName);


        }catch (IOException e){
            System.out.println("Exception Occurred"+e.getMessage());
        }
    }
}

//You can use do-while instead of while also to read every character in file.