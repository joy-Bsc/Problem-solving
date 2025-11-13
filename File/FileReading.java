package File;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileReading {

    public static void main(String[] args) {
        File f = new File("G:\\java_practice\\JAVA_FILES\\new_file.txt");

        try {
            FileReader reader = new FileReader(f);
            char[] charArray = new char[(int) f.length()];
            reader.read(charArray);
            System.out.println(charArray);

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        //reading file using scanner class
        try {
            Scanner scan = new Scanner(f);
            while (scan.hasNextLine()) {
                System.out.println(scan.nextLine());
            }
            scan.close();

        }

        catch(IOException e) {
            e.printStackTrace();
        }

        //buffer reader

        FileReader reader = null;

        try {
            reader = new FileReader(f);
            BufferedReader bufferedReader = new BufferedReader(reader);
            while (true){
                String line = bufferedReader.readLine();
                if(line == null){
                    break;
                }
                System.out.println(line);
            }
        }
        catch (IOException e){
            e.printStackTrace();
        }


    }
}
